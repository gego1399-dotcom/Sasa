package com.shakebugs.shake.internal;

import com.huawei.hms.android.HwBuildEx;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes4.dex */
public final class e3 extends AbstractC2777p0 {

    /* renamed from: e, reason: collision with root package name */
    private String f40460e;

    /* renamed from: f, reason: collision with root package name */
    private Integer f40461f;

    /* renamed from: g, reason: collision with root package name */
    private String f40462g;

    /* renamed from: h, reason: collision with root package name */
    private String f40463h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f40464i;

    /* renamed from: j, reason: collision with root package name */
    private Integer f40465j;

    /* renamed from: k, reason: collision with root package name */
    private Integer f40466k;

    /* renamed from: l, reason: collision with root package name */
    private int f40467l;
    private Integer m;
    private boolean n;

    /* renamed from: o, reason: collision with root package name */
    private Function1 f40468o;

    /* renamed from: p, reason: collision with root package name */
    private Function1 f40469p;

    /* renamed from: q, reason: collision with root package name */
    private Function1 f40470q;

    public /* synthetic */ e3(String str, Integer num, String str2, String str3, boolean z5, Integer num2, Integer num3, int i10, Integer num4, boolean z6, Function1 function1, Function1 function12, Function1 function13, int i11, String str4, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? "" : str, (i12 & 2) != 0 ? null : num, (i12 & 4) != 0 ? null : str2, (i12 & 8) != 0 ? "" : str3, (i12 & 16) != 0 ? true : z5, (i12 & 32) != 0 ? null : num2, (i12 & 64) != 0 ? null : num3, (i12 & 128) == 0 ? i10 : 1, (i12 & 256) != 0 ? Integer.valueOf(HwBuildEx.VersionCodes.CUR_DEVELOPMENT) : num4, (i12 & 512) != 0 ? false : z6, (i12 & 1024) != 0 ? null : function1, (i12 & 2048) != 0 ? null : function12, (i12 & 4096) == 0 ? function13 : null, (i12 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? -1 : i11, (i12 & 16384) != 0 ? "" : str4);
    }

    public final void a(Function1 function1) {
        this.f40468o = function1;
    }

    public final void b(Function1 function1) {
        this.f40470q = function1;
    }

    public final boolean d() {
        return this.f40464i;
    }

    public final int e() {
        return this.f40467l;
    }

    public final String f() {
        return this.f40460e;
    }

    public final Integer g() {
        return this.m;
    }

    public final Integer h() {
        return this.f40466k;
    }

    public final Integer i() {
        return this.f40465j;
    }

    public final boolean j() {
        return this.n;
    }

    public final String k() {
        return this.f40463h;
    }

    public final Function1 l() {
        return this.f40468o;
    }

    public final String m() {
        return this.f40462g;
    }

    public final Integer n() {
        return this.f40461f;
    }

    public final Function1 o() {
        return this.f40470q;
    }

    public final Function1 p() {
        return this.f40469p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(String key, Integer num, String str, String text, boolean z5, Integer num2, Integer num3, int i10, Integer num4, boolean z6, Function1 function1, Function1 function12, Function1 function13, int i11, String tag) {
        super(i11, 1, tag);
        Intrinsics.d(key, "key");
        Intrinsics.d(text, "text");
        Intrinsics.d(tag, "tag");
        this.f40460e = key;
        this.f40461f = num;
        this.f40462g = str;
        this.f40463h = text;
        this.f40464i = z5;
        this.f40465j = num2;
        this.f40466k = num3;
        this.f40467l = i10;
        this.m = num4;
        this.n = z6;
        this.f40468o = function1;
        this.f40469p = function12;
        this.f40470q = function13;
    }
}
