package com.oppwa.mobile.connect.payment.card;

import java.lang.ref.SoftReference;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    private static SoftReference<Pattern> f39718a;

    /* renamed from: b, reason: collision with root package name */
    private static SoftReference<Pattern> f39719b;

    /* renamed from: c, reason: collision with root package name */
    private static SoftReference<Pattern> f39720c;

    /* renamed from: d, reason: collision with root package name */
    private static SoftReference<Pattern> f39721d;

    /* renamed from: e, reason: collision with root package name */
    private static SoftReference<Pattern> f39722e;

    /* renamed from: f, reason: collision with root package name */
    private static SoftReference<Pattern> f39723f;

    /* renamed from: g, reason: collision with root package name */
    private static SoftReference<Pattern> f39724g;

    public static Pattern a() {
        if (!a(f39722e)) {
            f39722e = new SoftReference<>(Pattern.compile("[0-9]{3,4}"));
        }
        return f39722e.get();
    }

    public static Pattern b() {
        if (!a(f39720c)) {
            f39720c = new SoftReference<>(Pattern.compile("^1[0-2]$|^0[1-9]$"));
        }
        return f39720c.get();
    }

    public static Pattern c() {
        if (!a(f39721d)) {
            f39721d = new SoftReference<>(Pattern.compile("20[0-9]{2}"));
        }
        return f39721d.get();
    }

    public static Pattern d() {
        if (!a(f39718a)) {
            f39718a = new SoftReference<>(Pattern.compile(".{3,128}"));
        }
        return f39718a.get();
    }

    public static Pattern e() {
        if (!a(f39723f)) {
            f39723f = new SoftReference<>(Pattern.compile("^[0-9].*"));
        }
        return f39723f.get();
    }

    public static Pattern f() {
        if (!a(f39719b)) {
            f39719b = new SoftReference<>(Pattern.compile("[0-9]{10,19}"));
        }
        return f39719b.get();
    }

    public static Pattern g() {
        if (!a(f39724g)) {
            f39724g = new SoftReference<>(Pattern.compile("[0-9]{1,5}"));
        }
        return f39724g.get();
    }

    private static boolean a(SoftReference<Pattern> softReference) {
        return (softReference == null || softReference.get() == null) ? false : true;
    }
}
