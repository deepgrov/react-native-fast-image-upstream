package com.fastimage;

import androidx.annotation.NonNull;

import com.bumptech.glide.GlideBuilder;

// Glide's experimental settings that FastImage's AppGlideModule turns on.
// This one is built with Glide before 5.0.10, which has none of them:
// src/glide/releaseRaceFix's is built with later versions
// (glideHasReleaseRaceFix in build.gradle).
final class FastImageGlideExperiments {
    private FastImageGlideExperiments() {}

    static void applyOptions(@NonNull GlideBuilder builder) {}
}
