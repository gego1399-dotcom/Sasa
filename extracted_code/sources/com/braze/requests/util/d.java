package com.braze.requests.util;

import android.net.Uri;
import java.net.URL;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f25104a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f25105b;

    /* renamed from: c, reason: collision with root package name */
    public final URL f25106c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f25107d;

    public d(Uri uri) {
        Intrinsics.d(uri, "uri");
        this.f25105b = uri;
        String uri2 = uri.toString();
        this.f25104a = uri2;
        this.f25106c = new URL(uri2);
        this.f25107d = false;
    }

    public final String a() {
        return this.f25104a;
    }

    public final String toString() {
        return this.f25104a;
    }

    public /* synthetic */ d(String str) {
        this(str, false);
    }

    public d(String urlString, boolean z5) {
        Intrinsics.d(urlString, "urlString");
        this.f25105b = Uri.parse(urlString);
        this.f25104a = urlString;
        this.f25106c = new URL(urlString);
        this.f25107d = z5;
    }
}
