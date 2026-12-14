package de;

/* renamed from: de.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC2953d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42375a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ be.f f42376b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f42377c;

    public /* synthetic */ RunnableC2953d(be.f fVar, String str, int i10) {
        this.f42375a = i10;
        this.f42376b = fVar;
        this.f42377c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f42375a) {
            case 0:
                be.f fVar = this.f42376b;
                int i10 = fVar.f23006a;
                String str = this.f42377c;
                switch (i10) {
                    case 0:
                        fVar.f23007b.b(str);
                        break;
                    default:
                        fVar.f23007b.b(str);
                        break;
                }
            default:
                be.f fVar2 = this.f42376b;
                int i11 = fVar2.f23006a;
                String str2 = this.f42377c;
                switch (i11) {
                    case 0:
                        fVar2.f23007b.a(new Exception(str2));
                        break;
                    default:
                        fVar2.f23007b.a(new Exception(str2));
                        break;
                }
        }
    }
}
