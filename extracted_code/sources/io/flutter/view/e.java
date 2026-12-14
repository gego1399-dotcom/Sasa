package io.flutter.view;

import android.graphics.Rect;
import android.opengl.Matrix;
import android.text.SpannableString;
import android.text.TextUtils;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import de.C2959j;
import g0.AbstractC3328c;
import h1.AbstractC3533l;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: A, reason: collision with root package name */
    public String f47532A;

    /* renamed from: B, reason: collision with root package name */
    public String f47533B;

    /* renamed from: C, reason: collision with root package name */
    public int f47534C;

    /* renamed from: F, reason: collision with root package name */
    public long f47537F;

    /* renamed from: G, reason: collision with root package name */
    public int f47538G;

    /* renamed from: H, reason: collision with root package name */
    public int f47539H;

    /* renamed from: I, reason: collision with root package name */
    public int f47540I;

    /* renamed from: J, reason: collision with root package name */
    public float f47541J;

    /* renamed from: K, reason: collision with root package name */
    public String f47542K;

    /* renamed from: L, reason: collision with root package name */
    public String f47543L;

    /* renamed from: M, reason: collision with root package name */
    public float f47544M;

    /* renamed from: N, reason: collision with root package name */
    public float f47545N;

    /* renamed from: O, reason: collision with root package name */
    public float f47546O;

    /* renamed from: P, reason: collision with root package name */
    public float f47547P;

    /* renamed from: Q, reason: collision with root package name */
    public float[] f47548Q;

    /* renamed from: R, reason: collision with root package name */
    public float[] f47549R;

    /* renamed from: S, reason: collision with root package name */
    public e f47550S;

    /* renamed from: V, reason: collision with root package name */
    public ArrayList f47553V;

    /* renamed from: W, reason: collision with root package name */
    public d f47554W;

    /* renamed from: X, reason: collision with root package name */
    public d f47555X;

    /* renamed from: Z, reason: collision with root package name */
    public float[] f47557Z;

    /* renamed from: a, reason: collision with root package name */
    public final f f47558a;
    public float[] b0;

    /* renamed from: c, reason: collision with root package name */
    public long f47561c;
    public Rect c0;

    /* renamed from: d, reason: collision with root package name */
    public int f47562d;

    /* renamed from: e, reason: collision with root package name */
    public int f47563e;

    /* renamed from: f, reason: collision with root package name */
    public int f47564f;

    /* renamed from: g, reason: collision with root package name */
    public int f47565g;

    /* renamed from: h, reason: collision with root package name */
    public int f47566h;

    /* renamed from: i, reason: collision with root package name */
    public int f47567i;

    /* renamed from: j, reason: collision with root package name */
    public int f47568j;

    /* renamed from: k, reason: collision with root package name */
    public int f47569k;

    /* renamed from: l, reason: collision with root package name */
    public float f47570l;
    public float m;
    public float n;

    /* renamed from: o, reason: collision with root package name */
    public String f47571o;

    /* renamed from: p, reason: collision with root package name */
    public String f47572p;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f47573q;

    /* renamed from: r, reason: collision with root package name */
    public String f47574r;

    /* renamed from: s, reason: collision with root package name */
    public List f47575s;

    /* renamed from: t, reason: collision with root package name */
    public String f47576t;
    public ArrayList u;

    /* renamed from: v, reason: collision with root package name */
    public String f47577v;

    /* renamed from: w, reason: collision with root package name */
    public ArrayList f47578w;

    /* renamed from: x, reason: collision with root package name */
    public String f47579x;

    /* renamed from: y, reason: collision with root package name */
    public ArrayList f47580y;

    /* renamed from: z, reason: collision with root package name */
    public String f47581z;

    /* renamed from: b, reason: collision with root package name */
    public int f47560b = -1;

    /* renamed from: D, reason: collision with root package name */
    public int f47535D = -1;

    /* renamed from: E, reason: collision with root package name */
    public boolean f47536E = false;

    /* renamed from: T, reason: collision with root package name */
    public final ArrayList f47551T = new ArrayList();

    /* renamed from: U, reason: collision with root package name */
    public final ArrayList f47552U = new ArrayList();

    /* renamed from: Y, reason: collision with root package name */
    public boolean f47556Y = true;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f47559a0 = true;

    public e(f fVar) {
        this.f47558a = fVar;
    }

    public static boolean a(e eVar, c cVar) {
        return (eVar.f47562d & cVar.f47526a) != 0;
    }

    public static CharSequence b(e eVar) {
        int i10 = 5;
        C2959j c2959j = new C2959j(i10);
        c2959j.B(eVar.f47574r);
        c2959j.z(eVar.f47575s);
        c2959j.A(eVar.d());
        SpannableString D10 = c2959j.D();
        SpannableString e10 = eVar.e();
        C2959j c2959j2 = new C2959j(i10);
        c2959j2.B(eVar.f47579x);
        c2959j2.z(eVar.f47580y);
        c2959j2.A(eVar.d());
        CharSequence[] charSequenceArr = {D10, e10, c2959j2.D()};
        CharSequence charSequence = null;
        for (int i11 = 0; i11 < 3; i11++) {
            CharSequence charSequence2 = charSequenceArr[i11];
            if (charSequence2 != null && charSequence2.length() > 0) {
                charSequence = (charSequence == null || charSequence.length() == 0) ? charSequence2 : TextUtils.concat(charSequence, ", ", charSequence2);
            }
        }
        return charSequence;
    }

    public static ArrayList g(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr) {
        int i10 = byteBuffer.getInt();
        if (i10 == -1) {
            return null;
        }
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = byteBuffer.getInt();
            int i13 = byteBuffer.getInt();
            int i14 = AbstractC3533l._values()[byteBuffer.getInt()];
            int d7 = AbstractC3328c.d(i14);
            if (d7 == 0) {
                byteBuffer.getInt();
                h hVar = new h();
                hVar.f47605a = i12;
                hVar.f47606b = i13;
                hVar.f47607c = i14;
                arrayList.add(hVar);
            } else if (d7 == 1) {
                ByteBuffer byteBuffer2 = byteBufferArr[byteBuffer.getInt()];
                g gVar = new g();
                gVar.f47605a = i12;
                gVar.f47606b = i13;
                gVar.f47607c = i14;
                gVar.f47604d = StandardCharsets.UTF_8.decode(byteBuffer2).toString();
                arrayList.add(gVar);
            }
        }
        return arrayList;
    }

    public static void k(float[] fArr, float[] fArr2, float[] fArr3) {
        Matrix.multiplyMV(fArr, 0, fArr2, 0, fArr3, 0);
        float f6 = fArr[3];
        fArr[0] = fArr[0] / f6;
        fArr[1] = fArr[1] / f6;
        fArr[2] = fArr[2] / f6;
        fArr[3] = 0.0f;
    }

    public final void c(ArrayList arrayList) {
        if (h(12)) {
            arrayList.add(this);
        }
        Iterator it = this.f47551T.iterator();
        while (it.hasNext()) {
            ((e) it.next()).c(arrayList);
        }
    }

    public final String d() {
        String str = this.f47533B;
        return (str == null || str.isEmpty()) ? this.f47558a.m : this.f47533B;
    }

    public final SpannableString e() {
        C2959j c2959j = new C2959j(5);
        c2959j.B(this.f47572p);
        c2959j.z(this.f47573q);
        c2959j.C(this.f47532A);
        c2959j.A(d());
        return c2959j.D();
    }

    public final String f() {
        String str;
        if (h(13) && (str = this.f47572p) != null && !str.isEmpty()) {
            return this.f47572p;
        }
        Iterator it = this.f47551T.iterator();
        while (it.hasNext()) {
            String f6 = ((e) it.next()).f();
            if (f6 != null && !f6.isEmpty()) {
                return f6;
            }
        }
        return null;
    }

    public final boolean h(int i10) {
        return (this.f47561c & ((long) AbstractC3533l.h(i10))) != 0;
    }

    public final e i(float[] fArr, boolean z5) {
        float f6 = fArr[3];
        boolean z6 = false;
        float f10 = fArr[0] / f6;
        float f11 = fArr[1] / f6;
        if (f10 < this.f47544M || f10 >= this.f47546O || f11 < this.f47545N || f11 >= this.f47547P) {
            return null;
        }
        float[] fArr2 = new float[4];
        Iterator it = this.f47552U.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            if (!eVar.h(14)) {
                if (eVar.f47556Y) {
                    eVar.f47556Y = false;
                    if (eVar.f47557Z == null) {
                        eVar.f47557Z = new float[16];
                    }
                    if (!Matrix.invertM(eVar.f47557Z, 0, eVar.f47549R, 0)) {
                        Arrays.fill(eVar.f47557Z, BitmapDescriptorFactory.HUE_RED);
                    }
                }
                float[] fArr3 = fArr;
                Matrix.multiplyMV(fArr2, 0, eVar.f47557Z, 0, fArr3, 0);
                e i10 = eVar.i(fArr2, z5);
                if (i10 != null) {
                    return i10;
                }
                fArr = fArr3;
            }
        }
        if (z5 && this.f47567i != -1) {
            z6 = true;
        }
        if (j() || z6) {
            return this;
        }
        return null;
    }

    public final boolean j() {
        if (h(12)) {
            return false;
        }
        if (h(22)) {
            return true;
        }
        if (h(32)) {
            return false;
        }
        int i10 = this.f47562d;
        int i11 = f.f47582y;
        if ((i10 & (-61)) != 0 || (this.f47561c & 10682871) != 0) {
            return true;
        }
        String str = this.f47572p;
        if (str != null && !str.isEmpty()) {
            return true;
        }
        String str2 = this.f47574r;
        if (str2 != null && !str2.isEmpty()) {
            return true;
        }
        String str3 = this.f47579x;
        return (str3 == null || str3.isEmpty()) ? false : true;
    }

    public final void l(float[] fArr, HashSet hashSet, boolean z5) {
        hashSet.add(this);
        if (this.f47559a0) {
            z5 = true;
        }
        if (z5) {
            if (this.b0 == null) {
                this.b0 = new float[16];
            }
            if (this.f47548Q == null) {
                this.f47548Q = new float[16];
            }
            Matrix.multiplyMM(this.b0, 0, fArr, 0, this.f47548Q, 0);
            float[] fArr2 = {this.f47544M, this.f47545N, BitmapDescriptorFactory.HUE_RED, 1.0f};
            float[] fArr3 = new float[4];
            float[] fArr4 = new float[4];
            float[] fArr5 = new float[4];
            float[] fArr6 = new float[4];
            k(fArr3, this.b0, fArr2);
            fArr2[0] = this.f47546O;
            fArr2[1] = this.f47545N;
            k(fArr4, this.b0, fArr2);
            fArr2[0] = this.f47546O;
            fArr2[1] = this.f47547P;
            k(fArr5, this.b0, fArr2);
            fArr2[0] = this.f47544M;
            fArr2[1] = this.f47547P;
            k(fArr6, this.b0, fArr2);
            if (this.c0 == null) {
                this.c0 = new Rect();
            }
            this.c0.set(Math.round(Math.min(fArr3[0], Math.min(fArr4[0], Math.min(fArr5[0], fArr6[0])))), Math.round(Math.min(fArr3[1], Math.min(fArr4[1], Math.min(fArr5[1], fArr6[1])))), Math.round(Math.max(fArr3[0], Math.max(fArr4[0], Math.max(fArr5[0], fArr6[0])))), Math.round(Math.max(fArr3[1], Math.max(fArr4[1], Math.max(fArr5[1], fArr6[1])))));
            this.f47559a0 = false;
        }
        Iterator it = this.f47551T.iterator();
        int i10 = -1;
        while (it.hasNext()) {
            e eVar = (e) it.next();
            eVar.f47535D = i10;
            i10 = eVar.f47560b;
            eVar.l(this.b0, hashSet, z5);
        }
    }
}
