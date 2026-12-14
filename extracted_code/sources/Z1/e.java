package z1;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class e implements InterfaceC5371d {

    /* renamed from: d, reason: collision with root package name */
    public final l f58688d;

    /* renamed from: f, reason: collision with root package name */
    public int f58690f;

    /* renamed from: g, reason: collision with root package name */
    public int f58691g;

    /* renamed from: a, reason: collision with root package name */
    public l f58685a = null;

    /* renamed from: b, reason: collision with root package name */
    public boolean f58686b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f58687c = false;

    /* renamed from: e, reason: collision with root package name */
    public int f58689e = 1;

    /* renamed from: h, reason: collision with root package name */
    public int f58692h = 1;

    /* renamed from: i, reason: collision with root package name */
    public f f58693i = null;

    /* renamed from: j, reason: collision with root package name */
    public boolean f58694j = false;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f58695k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f58696l = new ArrayList();

    public e(l lVar) {
        this.f58688d = lVar;
    }

    @Override // z1.InterfaceC5371d
    public final void a(InterfaceC5371d interfaceC5371d) {
        ArrayList arrayList = this.f58696l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((e) it.next()).f58694j) {
                return;
            }
        }
        this.f58687c = true;
        l lVar = this.f58685a;
        if (lVar != null) {
            lVar.a(this);
        }
        if (this.f58686b) {
            this.f58688d.a(this);
            return;
        }
        Iterator it2 = arrayList.iterator();
        e eVar = null;
        int i10 = 0;
        while (it2.hasNext()) {
            e eVar2 = (e) it2.next();
            if (!(eVar2 instanceof f)) {
                i10++;
                eVar = eVar2;
            }
        }
        if (eVar != null && i10 == 1 && eVar.f58694j) {
            f fVar = this.f58693i;
            if (fVar != null) {
                if (!fVar.f58694j) {
                    return;
                } else {
                    this.f58690f = this.f58692h * fVar.f58691g;
                }
            }
            d(eVar.f58691g + this.f58690f);
        }
        l lVar2 = this.f58685a;
        if (lVar2 != null) {
            lVar2.a(this);
        }
    }

    public final void b(l lVar) {
        this.f58695k.add(lVar);
        if (this.f58694j) {
            lVar.a(lVar);
        }
    }

    public final void c() {
        this.f58696l.clear();
        this.f58695k.clear();
        this.f58694j = false;
        this.f58691g = 0;
        this.f58687c = false;
        this.f58686b = false;
    }

    public void d(int i10) {
        if (this.f58694j) {
            return;
        }
        this.f58694j = true;
        this.f58691g = i10;
        Iterator it = this.f58695k.iterator();
        while (it.hasNext()) {
            InterfaceC5371d interfaceC5371d = (InterfaceC5371d) it.next();
            interfaceC5371d.a(interfaceC5371d);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f58688d.f58703b.f58081W);
        sb2.append(":");
        switch (this.f58689e) {
            case 1:
                str = GrsBaseInfo.CountryCodeSource.UNKNOWN;
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb2.append(str);
        sb2.append("(");
        sb2.append(this.f58694j ? Integer.valueOf(this.f58691g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f58696l.size());
        sb2.append(":d=");
        sb2.append(this.f58695k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
