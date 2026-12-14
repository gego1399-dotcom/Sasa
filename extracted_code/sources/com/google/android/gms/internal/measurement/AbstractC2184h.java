package com.google.android.gms.internal.measurement;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;

/* renamed from: com.google.android.gms.internal.measurement.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2184h {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f30219a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static volatile F5 f30220b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile F5 f30221c;

    public static final File b(Uri uri) {
        if (!uri.getScheme().equals("file")) {
            throw new C2361y7("Scheme must be 'file'");
        }
        if (!TextUtils.isEmpty(uri.getQuery())) {
            throw new C2361y7("Did not expect uri to have query");
        }
        if (TextUtils.isEmpty(uri.getAuthority())) {
            return new File(uri.getPath());
        }
        throw new C2361y7("Did not expect uri to have authority");
    }

    public abstract int a();

    public abstract P8 c(int i10);

    public abstract Object d(int i10);

    public abstract Object e(P8 p82);
}
