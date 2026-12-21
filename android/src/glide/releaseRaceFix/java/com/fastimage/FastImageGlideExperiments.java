package com.fastimage;

import androidx.annotation.NonNull;

import com.bumptech.glide.GlideBuilder;

// Glide's experimental settings that FastImage's AppGlideModule turns on.
// This one is built with Glide 5.0.10 and later, src/glide/base's with earlier
// versions (glideHasReleaseRaceFix in build.gradle).
final class FastImageGlideExperiments {
    private FastImageGlideExperiments() {}

    // Frontia patch: turns on Glide's fix for a race in its engine that crashes the app.
    // Crash: IllegalStateException "Cannot recycle a resource while it is still acquired" or
    // "Cannot recycle a resource that has already been recycled", from EngineResource.recycle
    // in ResourceRecycler's message on the main thread (Android, first seen in Frontia 1.7.2
    // and frequent from 1.9.0, Crashlytics issue 55ee2dff86b8373610db6fe25aaa96f0).
    // Cause: when a Glide decode thread does a resource's last release (EngineJob's own hold,
    // after the main thread has already cleared the request), EngineResource.release takes the
    // count to 0 before Engine.onResourceReleased takes the resource out of the active
    // resources. A load of the same key on the main thread in between acquires it again from
    // the active resources, and the decode thread then puts the resource, now in use, in the
    // memory cache, which recycles it when it evicts it. With the fix, Engine.load skips an
    // active resource whose count is 0.
    // Upstream: bumptech/glide#5782 (fixed in 5.0.10 by bumptech/glide#5781, off by default).
    // Remove when: Glide turns the fix on by default or removes the setting. Tracked in DW-5381.
    static void applyOptions(@NonNull GlideBuilder builder) {
        builder.experimentalSetEnableActiveResourceReleaseRaceFix(true);
    }
}
