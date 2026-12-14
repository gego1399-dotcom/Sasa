package com.google.gson;

/* loaded from: classes.dex */
class Gson$2 extends x {
    @Override // com.google.gson.x
    public final Object b(Qe.a aVar) {
        if (aVar.l() != 9) {
            return Float.valueOf((float) aVar.nextDouble());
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
        float floatValue = number.floatValue();
        i.a(floatValue);
        if (!(number instanceof Float)) {
            number = Float.valueOf(floatValue);
        }
        bVar.k(number);
    }
}
