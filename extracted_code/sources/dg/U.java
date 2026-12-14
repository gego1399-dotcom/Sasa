package dg;

import com.incognia.internal.d7p;
import com.incognia.internal.pl2;

/* loaded from: classes.dex */
public final /* synthetic */ class U implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42533a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d7p f42534b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pl2 f42535c;

    public /* synthetic */ U(d7p d7pVar, pl2 pl2Var, int i10) {
        this.f42533a = i10;
        this.f42534b = d7pVar;
        this.f42535c = pl2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f42533a) {
            case 0:
                pl2.W(this.f42534b, this.f42535c);
                break;
            default:
                pl2.b(this.f42534b, this.f42535c);
                break;
        }
    }
}
