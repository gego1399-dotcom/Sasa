package com.google.android.gms.internal.auth;

import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.auth.s, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2081s {

    /* renamed from: a, reason: collision with root package name */
    public static final Uri f29437a = Uri.parse("content://com.google.android.gsf.gservices");

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f29438b;

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f29439c;

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f29440d;

    /* renamed from: e, reason: collision with root package name */
    public static HashMap f29441e;

    /* renamed from: f, reason: collision with root package name */
    public static final HashMap f29442f;

    /* renamed from: g, reason: collision with root package name */
    public static final HashMap f29443g;

    /* renamed from: h, reason: collision with root package name */
    public static final HashMap f29444h;

    /* renamed from: i, reason: collision with root package name */
    public static final HashMap f29445i;

    /* renamed from: j, reason: collision with root package name */
    public static Object f29446j;

    /* renamed from: k, reason: collision with root package name */
    public static final String[] f29447k;

    static {
        Uri.parse("content://com.google.android.gsf.gservices/prefix");
        f29438b = Pattern.compile("^(1|true|t|on|yes|y)$", 2);
        f29439c = Pattern.compile("^(0|false|f|off|no|n)$", 2);
        f29440d = new AtomicBoolean();
        f29442f = new HashMap(16, 1.0f);
        f29443g = new HashMap(16, 1.0f);
        f29444h = new HashMap(16, 1.0f);
        f29445i = new HashMap(16, 1.0f);
        f29447k = new String[0];
    }
}
