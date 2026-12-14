package dg;

import android.location.Location;
import com.incognia.internal.BGx;
import com.incognia.internal.J0;
import com.incognia.internal.K4F;
import com.incognia.internal.QYW;
import com.incognia.internal.V2;
import com.incognia.internal.XuT;
import com.incognia.internal.ayg;
import com.incognia.internal.cQM;
import com.incognia.internal.d7p;
import com.incognia.internal.fVX;
import com.incognia.internal.toE;
import com.incognia.internal.urQ;
import com.incognia.internal.y6C;
import com.incognia.internal.zZG;
import kotlin.jvm.functions.Function1;

/* renamed from: dg.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C2979j implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42572a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f42573b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42574c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f42575d;

    public /* synthetic */ C2979j(fVX fvx, Function1 function1, String str) {
        this.f42572a = 6;
        this.f42574c = fvx;
        this.f42573b = function1;
        this.f42575d = str;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42572a) {
            case 0:
                J0.b((urQ) this.f42574c, (cQM) this.f42575d, (Function1) this.f42573b);
                break;
            case 1:
                K4F.b((BGx) this.f42574c, (K4F) this.f42575d, (Function1) this.f42573b);
                break;
            case 2:
                QYW.b((Location) this.f42574c, (toE) this.f42575d, (V2) this.f42573b);
                break;
            case 3:
                V2.b((V2) this.f42574c, (Exception) this.f42575d, (toE) this.f42573b);
                break;
            case 4:
                XuT.W((XuT) this.f42574c, (Class) this.f42575d, (y6C) this.f42573b);
                break;
            case 5:
                ayg.b(this.f42574c, (zZG) this.f42575d, (Function1) this.f42573b);
                break;
            default:
                fVX.W((fVX) this.f42574c, (Function1) this.f42573b, (String) this.f42575d);
                break;
        }
    }

    public /* synthetic */ C2979j(Object obj, Object obj2, Object obj3, int i10) {
        this.f42572a = i10;
        this.f42574c = obj;
        this.f42575d = obj2;
        this.f42573b = obj3;
    }
}
