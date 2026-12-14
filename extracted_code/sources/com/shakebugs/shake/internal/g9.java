package com.shakebugs.shake.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class g9 extends AbstractC2777p0 {

    /* renamed from: e, reason: collision with root package name */
    private String f40560e;

    /* renamed from: f, reason: collision with root package name */
    private String f40561f;

    /* renamed from: g, reason: collision with root package name */
    private String f40562g;

    /* renamed from: h, reason: collision with root package name */
    private String f40563h;

    /* renamed from: i, reason: collision with root package name */
    private String f40564i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f40565j;

    /* renamed from: k, reason: collision with root package name */
    private Function1 f40566k;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ g9(java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, boolean r18, kotlin.jvm.functions.Function1 r19, int r20, java.lang.String r21, int r22, kotlin.jvm.internal.DefaultConstructorMarker r23) {
        /*
            r12 = this;
            r0 = r22
            r1 = r0 & 32
            if (r1 == 0) goto L9
            r1 = 1
            r8 = r1
            goto Lb
        L9:
            r8 = r18
        Lb:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L26
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r14)
            r6 = r16
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            int r1 = r1.hashCode()
            r10 = r1
            goto L2a
        L26:
            r6 = r16
            r10 = r20
        L2a:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L3a
            java.lang.String r0 = ""
            r11 = r0
        L31:
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r7 = r17
            r9 = r19
            goto L3d
        L3a:
            r11 = r21
            goto L31
        L3d:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.g9.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, kotlin.jvm.functions.Function1, int, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final String d() {
        return this.f40564i;
    }

    public final Function1 e() {
        return this.f40566k;
    }

    public final boolean f() {
        return this.f40565j;
    }

    public final String g() {
        return this.f40562g;
    }

    public final String h() {
        return this.f40560e;
    }

    public final String i() {
        return this.f40563h;
    }

    public final String j() {
        return this.f40561f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g9(String ticketId, String title, String subtitle, String time, String str, boolean z5, Function1 onPressed, int i10, String tag) {
        super(i10, 8, tag);
        Intrinsics.d(ticketId, "ticketId");
        Intrinsics.d(title, "title");
        Intrinsics.d(subtitle, "subtitle");
        Intrinsics.d(time, "time");
        Intrinsics.d(onPressed, "onPressed");
        Intrinsics.d(tag, "tag");
        this.f40560e = ticketId;
        this.f40561f = title;
        this.f40562g = subtitle;
        this.f40563h = time;
        this.f40564i = str;
        this.f40565j = z5;
        this.f40566k = onPressed;
    }
}
