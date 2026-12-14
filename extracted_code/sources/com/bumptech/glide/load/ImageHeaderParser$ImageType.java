package com.bumptech.glide.load;

import C6.d;

/* loaded from: classes3.dex */
public enum ImageHeaderParser$ImageType {
    GIF(true),
    JPEG(false),
    RAW(false),
    PNG_A(true),
    PNG(false),
    WEBP_A(true),
    WEBP(false),
    ANIMATED_WEBP(true),
    AVIF(true),
    ANIMATED_AVIF(true),
    UNKNOWN(false);


    /* renamed from: a, reason: collision with root package name */
    public final boolean f25517a;

    ImageHeaderParser$ImageType(boolean z5) {
        this.f25517a = z5;
    }

    public boolean hasAlpha() {
        return this.f25517a;
    }

    public boolean isWebp() {
        int i10 = d.f2624a[ordinal()];
        return i10 == 1 || i10 == 2 || i10 == 3;
    }
}
