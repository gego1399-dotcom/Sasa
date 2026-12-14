package Q0;

import java.io.Serializable;
import kotlin.collections.ArraysKt;

/* renamed from: Q0.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0710p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12646a;

    /* renamed from: b, reason: collision with root package name */
    public final C0709o f12647b;

    /* renamed from: c, reason: collision with root package name */
    public final C0709o f12648c;

    /* renamed from: d, reason: collision with root package name */
    public final C0709o f12649d;

    /* renamed from: e, reason: collision with root package name */
    public final C0709o f12650e;

    /* renamed from: f, reason: collision with root package name */
    public final Serializable f12651f;

    public C0710p(String str) {
        this.f12646a = 1;
        this.f12651f = str;
        this.f12647b = new C0709o(1, null);
        this.f12648c = new C0709o(0, null);
        this.f12649d = new C0709o(1, null);
        this.f12650e = new C0709o(0, null);
    }

    public final C0709o a() {
        switch (this.f12646a) {
        }
        return this.f12650e;
    }

    public final C0709o b() {
        switch (this.f12646a) {
        }
        return this.f12647b;
    }

    public final C0709o c() {
        switch (this.f12646a) {
        }
        return this.f12649d;
    }

    public final C0709o d() {
        switch (this.f12646a) {
        }
        return this.f12648c;
    }

    public final String toString() {
        switch (this.f12646a) {
            case 0:
                return ArraysKt.S((C0710p[]) this.f12651f, null, "innermostOf(", ")", null, 57);
            default:
                String str = (String) this.f12651f;
                return str != null ? Rh.C.i(')', "RectRulers(", str) : super.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0710p(C0710p[] c0710pArr) {
        this.f12646a = 0;
        this.f12651f = c0710pArr;
        int length = c0710pArr.length;
        C0709o[] c0709oArr = new C0709o[length];
        for (int i10 = 0; i10 < length; i10++) {
            c0709oArr[i10] = ((C0710p[]) this.f12651f)[i10].b();
        }
        this.f12647b = new C0709o(1, new r0(c0709oArr, 0));
        int length2 = ((C0710p[]) this.f12651f).length;
        C0709o[] c0709oArr2 = new C0709o[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            c0709oArr2[i11] = ((C0710p[]) this.f12651f)[i11].d();
        }
        this.f12648c = new C0709o(0, new C0708n(c0709oArr2, 0));
        int length3 = ((C0710p[]) this.f12651f).length;
        C0709o[] c0709oArr3 = new C0709o[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            c0709oArr3[i12] = ((C0710p[]) this.f12651f)[i12].c();
        }
        this.f12649d = new C0709o(1, new r0(c0709oArr3, 1));
        int length4 = ((C0710p[]) this.f12651f).length;
        C0709o[] c0709oArr4 = new C0709o[length4];
        for (int i13 = 0; i13 < length4; i13++) {
            c0709oArr4[i13] = ((C0710p[]) this.f12651f)[i13].a();
        }
        this.f12650e = new C0709o(0, new C0708n(c0709oArr4, 1));
    }
}
