package z4;

import android.graphics.Matrix;
import android.graphics.Paint;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import y.C5263f;

/* loaded from: classes3.dex */
public final class i extends j {

    /* renamed from: a, reason: collision with root package name */
    public final Matrix f59012a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f59013b;

    /* renamed from: c, reason: collision with root package name */
    public float f59014c;

    /* renamed from: d, reason: collision with root package name */
    public float f59015d;

    /* renamed from: e, reason: collision with root package name */
    public float f59016e;

    /* renamed from: f, reason: collision with root package name */
    public float f59017f;

    /* renamed from: g, reason: collision with root package name */
    public float f59018g;

    /* renamed from: h, reason: collision with root package name */
    public float f59019h;

    /* renamed from: i, reason: collision with root package name */
    public float f59020i;

    /* renamed from: j, reason: collision with root package name */
    public final Matrix f59021j;

    /* renamed from: k, reason: collision with root package name */
    public String f59022k;

    public i() {
        this.f59012a = new Matrix();
        this.f59013b = new ArrayList();
        this.f59014c = BitmapDescriptorFactory.HUE_RED;
        this.f59015d = BitmapDescriptorFactory.HUE_RED;
        this.f59016e = BitmapDescriptorFactory.HUE_RED;
        this.f59017f = 1.0f;
        this.f59018g = 1.0f;
        this.f59019h = BitmapDescriptorFactory.HUE_RED;
        this.f59020i = BitmapDescriptorFactory.HUE_RED;
        this.f59021j = new Matrix();
        this.f59022k = null;
    }

    @Override // z4.j
    public final boolean a() {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f59013b;
            if (i10 >= arrayList.size()) {
                return false;
            }
            if (((j) arrayList.get(i10)).a()) {
                return true;
            }
            i10++;
        }
    }

    @Override // z4.j
    public final boolean b(int[] iArr) {
        int i10 = 0;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList = this.f59013b;
            if (i10 >= arrayList.size()) {
                return z5;
            }
            z5 |= ((j) arrayList.get(i10)).b(iArr);
            i10++;
        }
    }

    public final void c() {
        Matrix matrix = this.f59021j;
        matrix.reset();
        matrix.postTranslate(-this.f59015d, -this.f59016e);
        matrix.postScale(this.f59017f, this.f59018g);
        matrix.postRotate(this.f59014c, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
        matrix.postTranslate(this.f59019h + this.f59015d, this.f59020i + this.f59016e);
    }

    public String getGroupName() {
        return this.f59022k;
    }

    public Matrix getLocalMatrix() {
        return this.f59021j;
    }

    public float getPivotX() {
        return this.f59015d;
    }

    public float getPivotY() {
        return this.f59016e;
    }

    public float getRotation() {
        return this.f59014c;
    }

    public float getScaleX() {
        return this.f59017f;
    }

    public float getScaleY() {
        return this.f59018g;
    }

    public float getTranslateX() {
        return this.f59019h;
    }

    public float getTranslateY() {
        return this.f59020i;
    }

    public void setPivotX(float f6) {
        if (f6 != this.f59015d) {
            this.f59015d = f6;
            c();
        }
    }

    public void setPivotY(float f6) {
        if (f6 != this.f59016e) {
            this.f59016e = f6;
            c();
        }
    }

    public void setRotation(float f6) {
        if (f6 != this.f59014c) {
            this.f59014c = f6;
            c();
        }
    }

    public void setScaleX(float f6) {
        if (f6 != this.f59017f) {
            this.f59017f = f6;
            c();
        }
    }

    public void setScaleY(float f6) {
        if (f6 != this.f59018g) {
            this.f59018g = f6;
            c();
        }
    }

    public void setTranslateX(float f6) {
        if (f6 != this.f59019h) {
            this.f59019h = f6;
            c();
        }
    }

    public void setTranslateY(float f6) {
        if (f6 != this.f59020i) {
            this.f59020i = f6;
            c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(i iVar, C5263f c5263f) {
        g gVar;
        this.f59012a = new Matrix();
        this.f59013b = new ArrayList();
        this.f59014c = BitmapDescriptorFactory.HUE_RED;
        this.f59015d = BitmapDescriptorFactory.HUE_RED;
        this.f59016e = BitmapDescriptorFactory.HUE_RED;
        this.f59017f = 1.0f;
        this.f59018g = 1.0f;
        this.f59019h = BitmapDescriptorFactory.HUE_RED;
        this.f59020i = BitmapDescriptorFactory.HUE_RED;
        Matrix matrix = new Matrix();
        this.f59021j = matrix;
        this.f59022k = null;
        this.f59014c = iVar.f59014c;
        this.f59015d = iVar.f59015d;
        this.f59016e = iVar.f59016e;
        this.f59017f = iVar.f59017f;
        this.f59018g = iVar.f59018g;
        this.f59019h = iVar.f59019h;
        this.f59020i = iVar.f59020i;
        String str = iVar.f59022k;
        this.f59022k = str;
        if (str != null) {
            c5263f.put(str, this);
        }
        matrix.set(iVar.f59021j);
        ArrayList arrayList = iVar.f59013b;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Object obj = arrayList.get(i10);
            if (obj instanceof i) {
                this.f59013b.add(new i((i) obj, c5263f));
            } else {
                if (obj instanceof h) {
                    h hVar = (h) obj;
                    h hVar2 = new h(hVar);
                    hVar2.f59004e = BitmapDescriptorFactory.HUE_RED;
                    hVar2.f59006g = 1.0f;
                    hVar2.f59007h = 1.0f;
                    hVar2.f59008i = BitmapDescriptorFactory.HUE_RED;
                    hVar2.f59009j = 1.0f;
                    hVar2.f59010k = BitmapDescriptorFactory.HUE_RED;
                    hVar2.f59011l = Paint.Cap.BUTT;
                    hVar2.m = Paint.Join.MITER;
                    hVar2.n = 4.0f;
                    hVar2.f59003d = hVar.f59003d;
                    hVar2.f59004e = hVar.f59004e;
                    hVar2.f59006g = hVar.f59006g;
                    hVar2.f59005f = hVar.f59005f;
                    hVar2.f59025c = hVar.f59025c;
                    hVar2.f59007h = hVar.f59007h;
                    hVar2.f59008i = hVar.f59008i;
                    hVar2.f59009j = hVar.f59009j;
                    hVar2.f59010k = hVar.f59010k;
                    hVar2.f59011l = hVar.f59011l;
                    hVar2.m = hVar.m;
                    hVar2.n = hVar.n;
                    gVar = hVar2;
                } else if (obj instanceof g) {
                    gVar = new g((g) obj);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.f59013b.add(gVar);
                Object obj2 = gVar.f59024b;
                if (obj2 != null) {
                    c5263f.put(obj2, gVar);
                }
            }
        }
    }
}
