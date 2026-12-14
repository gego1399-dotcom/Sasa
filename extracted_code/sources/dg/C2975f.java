package dg;

import com.incognia.internal.Dl;
import com.incognia.internal.FmN;
import com.incognia.internal.FnB;
import com.incognia.internal.Jup;
import com.incognia.internal.P0;
import com.incognia.internal.Xtf;
import com.incognia.internal.XuT;
import com.incognia.internal.d7p;
import com.incognia.internal.hm;
import com.incognia.internal.i1;
import com.incognia.internal.thS;
import com.incognia.internal.xSL;
import com.incognia.internal.y6C;
import com.incognia.internal.yi;
import com.incognia.internal.zZG;
import kotlin.jvm.functions.Function1;

/* renamed from: dg.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C2975f implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42562a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f42563b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42564c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f42565d;

    public /* synthetic */ C2975f(Object obj, P0 p02, Function1 function1, int i10) {
        this.f42562a = i10;
        this.f42563b = obj;
        this.f42565d = p02;
        this.f42564c = function1;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42562a) {
            case 0:
                FmN.b(this.f42563b, (Function1) this.f42564c, (Xtf) this.f42565d);
                break;
            case 1:
                Jup.b(this.f42563b, (Dl) this.f42565d, (Function1) this.f42564c);
                break;
            case 2:
                XuT.b((XuT) this.f42563b, (Class) this.f42564c, (y6C) this.f42565d);
                break;
            case 3:
                i1.b(this.f42563b, (hm) this.f42565d, (Function1) this.f42564c);
                break;
            case 4:
                xSL.b(this.f42563b, (thS) this.f42565d, (Function1) this.f42564c);
                break;
            case 5:
                yi.b(this.f42563b, (Function1) this.f42564c, (FnB) this.f42565d);
                break;
            default:
                zZG.b((zZG) this.f42563b, (Function1) this.f42564c, (Function1) this.f42565d);
                break;
        }
    }

    public /* synthetic */ C2975f(Object obj, Object obj2, Object obj3, int i10) {
        this.f42562a = i10;
        this.f42563b = obj;
        this.f42564c = obj2;
        this.f42565d = obj3;
    }
}
