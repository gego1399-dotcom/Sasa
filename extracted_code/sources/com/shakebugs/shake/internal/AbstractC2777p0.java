package com.shakebugs.shake.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.p0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC2777p0 {

    /* renamed from: d, reason: collision with root package name */
    public static final a f40947d = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final int f40948a;

    /* renamed from: b, reason: collision with root package name */
    private final int f40949b;

    /* renamed from: c, reason: collision with root package name */
    private final String f40950c;

    /* renamed from: com.shakebugs.shake.internal.p0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public AbstractC2777p0(int i10, int i11, String tag) {
        Intrinsics.d(tag, "tag");
        this.f40948a = i10;
        this.f40949b = i11;
        this.f40950c = tag;
    }

    public final int a() {
        return this.f40948a;
    }

    public final String b() {
        return this.f40950c;
    }

    public final int c() {
        return this.f40949b;
    }
}
