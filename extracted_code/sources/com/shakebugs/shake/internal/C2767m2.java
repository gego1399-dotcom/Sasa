package com.shakebugs.shake.internal;

import android.content.Context;
import com.shakebugs.shake.form.ShakeAttachments;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.m2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2767m2 {

    /* renamed from: h, reason: collision with root package name */
    public static final a f40828h = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Context f40829a;

    /* renamed from: b, reason: collision with root package name */
    private final File f40830b;

    /* renamed from: c, reason: collision with root package name */
    private final File f40831c;

    /* renamed from: d, reason: collision with root package name */
    private final File f40832d;

    /* renamed from: e, reason: collision with root package name */
    private final File f40833e;

    /* renamed from: f, reason: collision with root package name */
    private final File f40834f;

    /* renamed from: g, reason: collision with root package name */
    private final File f40835g;

    /* renamed from: com.shakebugs.shake.internal.m2$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C2767m2(Context context) {
        Intrinsics.d(context, "context");
        this.f40829a = context;
        File dir = context.getDir("screenshots", 0);
        Intrinsics.c(dir, "context.getDir(SCREENSHO…ME, Context.MODE_PRIVATE)");
        this.f40830b = dir;
        File dir2 = context.getDir("videos", 0);
        Intrinsics.c(dir2, "context.getDir(RECORDING…ME, Context.MODE_PRIVATE)");
        this.f40831c = dir2;
        File dir3 = context.getDir(ShakeAttachments.TYPE, 0);
        Intrinsics.c(dir3, "context.getDir(ATTACHMEN…RY, Context.MODE_PRIVATE)");
        this.f40832d = dir3;
        File dir4 = context.getDir("drawings", 0);
        Intrinsics.c(dir4, "context.getDir(DRAWINGS_…RY, Context.MODE_PRIVATE)");
        this.f40833e = dir4;
        File dir5 = context.getDir("inapp_recording", 0);
        Intrinsics.c(dir5, "context.getDir(INAPP_REC…IR, Context.MODE_PRIVATE)");
        this.f40834f = dir5;
        File dir6 = context.getDir("auto_recording", 0);
        Intrinsics.c(dir6, "context.getDir(AUTO_RECO…IR, Context.MODE_PRIVATE)");
        this.f40835g = dir6;
    }

    public final void a() {
        C2723b2.a(this.f40830b, true);
        C2723b2.a(this.f40831c, true);
        C2723b2.a(this.f40832d, true);
        C2723b2.a(this.f40833e, true);
    }

    public final File b() {
        return this.f40832d;
    }

    public final File c() {
        return this.f40835g;
    }

    public final File d() {
        return this.f40833e;
    }

    public final File e() {
        return this.f40834f;
    }

    public final String f() {
        String absolutePath = new File(this.f40829a.getDir("screenshots", 0), "screenshot" + C2723b2.a() + ".jpeg").getAbsolutePath();
        Intrinsics.c(absolutePath, "File(directory, fileName).absolutePath");
        return absolutePath;
    }

    public final String g() {
        String absolutePath = new File(this.f40829a.getDir("videos", 0), "video" + C2723b2.a() + ".mp4").getAbsolutePath();
        Intrinsics.c(absolutePath, "File(directory, fileName).absolutePath");
        return absolutePath;
    }
}
