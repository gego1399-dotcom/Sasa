package X5;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18303a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.requests.d f18304b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f18305c;

    public /* synthetic */ c(com.braze.requests.d dVar, ArrayList arrayList, int i10) {
        this.f18303a = i10;
        this.f18304b = dVar;
        this.f18305c = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f18303a) {
            case 0:
                return com.braze.requests.d.b(this.f18304b, this.f18305c);
            default:
                return com.braze.requests.d.a(this.f18304b, this.f18305c);
        }
    }
}
