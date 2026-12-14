package Tc;

import android.graphics.Matrix;
import android.graphics.Path;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public float f15807a;

    /* renamed from: b, reason: collision with root package name */
    public float f15808b;

    /* renamed from: c, reason: collision with root package name */
    public float f15809c;

    /* renamed from: d, reason: collision with root package name */
    public float f15810d;

    /* renamed from: e, reason: collision with root package name */
    public float f15811e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f15812f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f15813g = new ArrayList();

    public t() {
        d(BitmapDescriptorFactory.HUE_RED, 270.0f, BitmapDescriptorFactory.HUE_RED);
    }

    public final void a(float f6) {
        float f10 = this.f15810d;
        if (f10 == f6) {
            return;
        }
        float f11 = ((f6 - f10) + 360.0f) % 360.0f;
        if (f11 > 180.0f) {
            return;
        }
        float f12 = this.f15808b;
        float f13 = this.f15809c;
        p pVar = new p(f12, f13, f12, f13);
        pVar.f15800f = this.f15810d;
        pVar.f15801g = f11;
        this.f15813g.add(new n(pVar));
        this.f15810d = f6;
    }

    public final void b(Matrix matrix, Path path) {
        ArrayList arrayList = this.f15812f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((r) arrayList.get(i10)).a(matrix, path);
        }
    }

    public final void c(float f6, float f10) {
        q qVar = new q();
        qVar.f15802b = f6;
        qVar.f15803c = f10;
        this.f15812f.add(qVar);
        o oVar = new o(qVar, this.f15808b, this.f15809c);
        float b7 = oVar.b() + 270.0f;
        float b8 = oVar.b() + 270.0f;
        a(b7);
        this.f15813g.add(oVar);
        this.f15810d = b8;
        this.f15808b = f6;
        this.f15809c = f10;
    }

    public final void d(float f6, float f10, float f11) {
        this.f15807a = f6;
        this.f15808b = BitmapDescriptorFactory.HUE_RED;
        this.f15809c = f6;
        this.f15810d = f10;
        this.f15811e = (f10 + f11) % 360.0f;
        this.f15812f.clear();
        this.f15813g.clear();
    }
}
