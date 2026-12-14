package com.google.gson;

/* loaded from: classes.dex */
public enum s extends w {
    public s() {
        super("DOUBLE", 0);
    }

    @Override // com.google.gson.w
    public final Number a(Qe.a aVar) {
        return Double.valueOf(aVar.nextDouble());
    }
}
