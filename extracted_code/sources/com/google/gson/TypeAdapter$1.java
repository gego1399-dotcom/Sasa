package com.google.gson;

/* loaded from: classes.dex */
class TypeAdapter$1 extends x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f33172a;

    public TypeAdapter$1(x xVar) {
        this.f33172a = xVar;
    }

    @Override // com.google.gson.x
    public final Object b(Qe.a aVar) {
        if (aVar.l() != 9) {
            return this.f33172a.b(aVar);
        }
        aVar.i();
        return null;
    }

    @Override // com.google.gson.x
    public final void c(Qe.b bVar, Object obj) {
        if (obj == null) {
            bVar.e();
        } else {
            this.f33172a.c(bVar, obj);
        }
    }
}
