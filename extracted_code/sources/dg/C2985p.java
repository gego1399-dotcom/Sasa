package dg;

import com.incognia.internal.APn;
import com.incognia.internal.MDG;
import com.incognia.internal.cQM;
import com.incognia.internal.e7L;
import com.incognia.internal.rCM;
import java.util.ArrayList;
import java.util.List;

/* renamed from: dg.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C2985p implements APn, e7L {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MDG f42592a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f42593b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f42594c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rCM f42595d;

    public /* synthetic */ C2985p(MDG mdg, String str, ArrayList arrayList, rCM rcm) {
        this.f42592a = mdg;
        this.f42593b = str;
        this.f42594c = arrayList;
        this.f42595d = rcm;
    }

    @Override // com.incognia.internal.e7L
    public void b(cQM cqm) {
        MDG.b(this.f42592a, this.f42593b, (List) this.f42594c, this.f42595d, cqm);
    }

    @Override // com.incognia.internal.APn
    public void onSuccess(Object obj) {
        MDG.b(this.f42592a, this.f42593b, this.f42594c, this.f42595d, obj);
    }
}
