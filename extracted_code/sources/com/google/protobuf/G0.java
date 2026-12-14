package com.google.protobuf;

/* loaded from: classes.dex */
public final class G0 extends E0 {
    @Override // com.google.protobuf.E0
    public final F0 a(Object obj) {
        J j10 = (J) obj;
        F0 f02 = j10.unknownFields;
        if (f02 != F0.f33373f) {
            return f02;
        }
        F0 f03 = new F0();
        j10.unknownFields = f03;
        return f03;
    }
}
