package com.google.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Collection;
import java.util.List;

/* renamed from: com.google.protobuf.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2647c implements InterfaceC2668m0 {
    protected int memoizedHashCode;

    @Deprecated
    public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        AbstractC2645b.addAll((Iterable) iterable, (List) collection);
    }

    public static void checkByteStringIsUtf8(AbstractC2663k abstractC2663k) throws IllegalArgumentException {
        if (!abstractC2663k.w()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    public final String a(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    public abstract int getSerializedSize(y0 y0Var);

    public D0 newUninitializedMessageException() {
        return new D0();
    }

    public byte[] toByteArray() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            C2675q J02 = AbstractC2680t.J0(bArr);
            writeTo(J02);
            J02.c0();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException(a("byte array"), e10);
        }
    }

    public AbstractC2663k toByteString() {
        try {
            int serializedSize = getSerializedSize();
            C2659i c2659i = AbstractC2663k.f33463b;
            V2.r rVar = new V2.r(serializedSize);
            writeTo(rVar.l());
            return rVar.j();
        } catch (IOException e10) {
            throw new RuntimeException(a("ByteString"), e10);
        }
    }

    public void writeDelimitedTo(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        C2678s K02 = AbstractC2680t.K0(outputStream, AbstractC2680t.u0(AbstractC2680t.F0(serializedSize) + serializedSize));
        K02.d1(serializedSize);
        writeTo(K02);
        K02.m1();
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        C2678s K02 = AbstractC2680t.K0(outputStream, AbstractC2680t.u0(getSerializedSize()));
        writeTo(K02);
        K02.m1();
    }

    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        AbstractC2645b.addAll((Iterable) iterable, (List) list);
    }
}
