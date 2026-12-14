package com.google.gson;

/* loaded from: classes.dex */
class Gson$1 extends x {
    @Override // com.google.gson.x
    public final Object b(Qe.a aVar) {
        if (aVar.l() != 9) {
            return Double.valueOf(aVar.nextDouble());
        }
        aVar.i();
        return null;
    }

    @Override // com.google.gson.x
    public final void c(Qe.b bVar, Object obj) {
        Number number = (Number) obj;
        if (number == null) {
            bVar.e();
            return;
        }
        double doubleValue = number.doubleValue();
        i.a(doubleValue);
        bVar.h(doubleValue);
    }
}
