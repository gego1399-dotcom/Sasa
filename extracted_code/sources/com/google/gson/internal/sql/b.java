package com.google.gson.internal.sql;

import com.google.gson.y;
import java.sql.Date;
import java.sql.Timestamp;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f33321a;

    /* renamed from: b, reason: collision with root package name */
    public static final a f33322b;

    /* renamed from: c, reason: collision with root package name */
    public static final a f33323c;

    /* renamed from: d, reason: collision with root package name */
    public static final y f33324d;

    /* renamed from: e, reason: collision with root package name */
    public static final y f33325e;

    /* renamed from: f, reason: collision with root package name */
    public static final y f33326f;

    static {
        boolean z5;
        try {
            Class.forName("java.sql.Date");
            z5 = true;
        } catch (ClassNotFoundException unused) {
            z5 = false;
        }
        f33321a = z5;
        if (z5) {
            f33322b = new a(0, Date.class);
            f33323c = new a(1, Timestamp.class);
            f33324d = SqlDateTypeAdapter.f33314b;
            f33325e = SqlTimeTypeAdapter.f33316b;
            f33326f = SqlTimestampTypeAdapter.f33318b;
            return;
        }
        f33322b = null;
        f33323c = null;
        f33324d = null;
        f33325e = null;
        f33326f = null;
    }
}
