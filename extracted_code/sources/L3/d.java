package L3;

import A.B;
import C2.AbstractC0209b;
import P4.y;
import android.graphics.Color;
import androidx.room.I;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f9686a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9687b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f9688c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f9689d;

    /* renamed from: e, reason: collision with root package name */
    public final float f9690e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f9691f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f9692g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f9693h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f9694i;

    /* renamed from: j, reason: collision with root package name */
    public final int f9695j;

    public d(String str, int i10, Integer num, Integer num2, float f6, boolean z5, boolean z6, boolean z10, boolean z11, int i11) {
        this.f9686a = str;
        this.f9687b = i10;
        this.f9688c = num;
        this.f9689d = num2;
        this.f9690e = f6;
        this.f9691f = z5;
        this.f9692g = z6;
        this.f9693h = z10;
        this.f9694i = z11;
        this.f9695j = i11;
    }

    public static int a(String str) {
        boolean z5;
        try {
            int parseInt = Integer.parseInt(str.trim());
            switch (parseInt) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    z5 = true;
                    break;
                default:
                    z5 = false;
                    break;
            }
            if (z5) {
                return parseInt;
            }
        } catch (NumberFormatException unused) {
        }
        B.v("Ignoring unknown alignment: ", str, "SsaStyle");
        return -1;
    }

    public static boolean b(String str) {
        try {
            int parseInt = Integer.parseInt(str);
            return parseInt == 1 || parseInt == -1;
        } catch (NumberFormatException e10) {
            AbstractC0209b.h("SsaStyle", "Failed to parse boolean value: '" + str + "'", e10);
            return false;
        }
    }

    public static Integer c(String str) {
        try {
            long parseLong = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            y.k(parseLong <= 4294967295L);
            return Integer.valueOf(Color.argb(I.R(((parseLong >> 24) & 255) ^ 255), I.R(parseLong & 255), I.R((parseLong >> 8) & 255), I.R((parseLong >> 16) & 255)));
        } catch (IllegalArgumentException e10) {
            AbstractC0209b.h("SsaStyle", "Failed to parse color expression: '" + str + "'", e10);
            return null;
        }
    }
}
