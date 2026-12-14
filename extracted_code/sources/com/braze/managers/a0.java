package com.braze.managers;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import org.mp4parser.boxes.threegpp.ts26244.AuthorBox;

/* loaded from: classes3.dex */
public abstract class a0 {
    public static String a(String host, String mite, String auth, String str, int i10) {
        Intrinsics.d(host, "host");
        Intrinsics.d(mite, "mite");
        Intrinsics.d(auth, "auth");
        if (!kotlin.text.p.m1(host, "http://", false) && !kotlin.text.p.m1(host, "https://", false)) {
            host = "https://".concat(host);
        }
        Uri.Builder buildUpon = Uri.parse(host).buildUpon();
        buildUpon.appendPath("sse");
        buildUpon.appendQueryParameter("mite", mite);
        buildUpon.appendQueryParameter(AuthorBox.TYPE, auth);
        buildUpon.appendQueryParameter("attempts", String.valueOf(i10));
        if (str != null) {
            buildUpon.appendQueryParameter("rcs", str);
        }
        String uri = buildUpon.build().toString();
        Intrinsics.c(uri, "toString(...)");
        return uri;
    }
}
