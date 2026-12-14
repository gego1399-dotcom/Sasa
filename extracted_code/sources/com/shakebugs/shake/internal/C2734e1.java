package com.shakebugs.shake.internal;

import android.content.Context;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import java.io.File;

/* renamed from: com.shakebugs.shake.internal.e1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C2734e1 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f40452a;

    /* renamed from: b, reason: collision with root package name */
    private final o6 f40453b;

    public C2734e1(Context context, o6 o6Var) {
        this.f40452a = context;
        this.f40453b = o6Var;
    }

    public void a(ShakeReport shakeReport) {
        try {
            this.f40453b.a(shakeReport, d());
        } catch (Exception unused) {
            d4.a("Failed to set crash report.");
        }
    }

    public void b() {
        try {
            File e10 = e();
            if (e10.exists()) {
                e10.delete();
            }
        } catch (Exception e11) {
            d4.a("Failed to delete crash file", e11);
        }
    }

    public File c() {
        try {
            return new File(d(), "video.mp4");
        } catch (Exception e10) {
            d4.a("Failed to get recording file.", e10);
            return null;
        }
    }

    public File d() {
        File file = null;
        try {
            file = this.f40452a.getDir("crash", 0);
            file.mkdirs();
            return file;
        } catch (Exception e10) {
            d4.a("Failed to get crash dir.", e10);
            return file;
        }
    }

    public File e() {
        try {
            return new File(d(), "report.object");
        } catch (Exception e10) {
            d4.a("Failed to get crash file.", e10);
            return null;
        }
    }

    public ShakeReport f() {
        ShakeReport shakeReport;
        try {
            shakeReport = this.f40453b.b(e());
            try {
                b();
                return shakeReport;
            } catch (Exception unused) {
                d4.a("Failed to set crash report.");
                return shakeReport;
            }
        } catch (Exception unused2) {
            shakeReport = null;
        }
    }

    public boolean g() {
        return a6.a(this.f40452a, "sendVideo");
    }

    public boolean a() {
        try {
            return e().exists();
        } catch (Exception e10) {
            d4.a("Failed to check crash presence.", e10);
            return false;
        }
    }

    public void a(boolean z5) {
        a6.a(this.f40452a, "sendVideo", z5);
    }
}
