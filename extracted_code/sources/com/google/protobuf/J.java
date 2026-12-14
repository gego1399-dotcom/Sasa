package com.google.protobuf;

import com.google.android.gms.internal.identity.C2111q;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class J extends AbstractC2647c {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, J> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected F0 unknownFields;

    public J() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = F0.f33373f;
    }

    public static H access$000(AbstractC2684v abstractC2684v) {
        abstractC2684v.getClass();
        return (H) abstractC2684v;
    }

    public static void b(J j10) {
        if (j10 == null || j10.isInitialized()) {
            return;
        }
        D0 newUninitializedMessageException = j10.newUninitializedMessageException();
        newUninitializedMessageException.getClass();
        throw new W(newUninitializedMessageException.getMessage());
    }

    public static J c(J j10, InputStream inputStream, C2688x c2688x) {
        try {
            int read = inputStream.read();
            if (read == -1) {
                return null;
            }
            AbstractC2671o g8 = AbstractC2671o.g(new C2643a(AbstractC2671o.s(read, inputStream), inputStream));
            J parsePartialFrom = parsePartialFrom(j10, g8, c2688x);
            g8.a(0);
            return parsePartialFrom;
        } catch (W e10) {
            if (e10.f33415a) {
                throw new W(e10.getMessage(), e10);
            }
            throw e10;
        } catch (IOException e11) {
            throw new W(e11.getMessage(), e11);
        }
    }

    public static J d(J j10, byte[] bArr, int i10, int i11, C2688x c2688x) {
        J newMutableInstance = j10.newMutableInstance();
        try {
            C2685v0 c2685v0 = C2685v0.f33528c;
            c2685v0.getClass();
            y0 a2 = c2685v0.a(newMutableInstance.getClass());
            a2.f(newMutableInstance, bArr, i10, i10 + i11, new com.google.android.gms.internal.auth.P(c2688x));
            a2.a(newMutableInstance);
            return newMutableInstance;
        } catch (D0 e10) {
            throw new W(e10.getMessage());
        } catch (W e11) {
            if (e11.f33415a) {
                throw new W(e11.getMessage(), e11);
            }
            throw e11;
        } catch (IOException e12) {
            if (e12.getCause() instanceof W) {
                throw ((W) e12.getCause());
            }
            throw new W(e12.getMessage(), e12);
        } catch (IndexOutOfBoundsException unused) {
            throw W.g();
        }
    }

    public static L emptyBooleanList() {
        return C2653f.r();
    }

    public static M emptyDoubleList() {
        return C2682u.r();
    }

    public static Q emptyFloatList() {
        return C.r();
    }

    public static S emptyIntList() {
        return K.r();
    }

    public static T emptyLongList() {
        return C2650d0.r();
    }

    public static <E> U emptyProtobufList() {
        return C2687w0.f33532d;
    }

    public static <T extends J> T getDefaultInstance(Class<T> cls) {
        T t9 = (T) defaultInstanceMap.get(cls);
        if (t9 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t9 = (T) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (t9 != null) {
            return t9;
        }
        T t10 = (T) ((J) N0.b(cls)).getDefaultInstanceForType();
        if (t10 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t10);
        return t10;
    }

    public static Method getMethodOrDie(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e10);
        }
    }

    public static Object invokeOrDie(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static S mutableCopy(S s6) {
        int size = s6.size();
        return ((K) s6).i(size == 0 ? 10 : size * 2);
    }

    public static Object newMessageInfo(InterfaceC2668m0 interfaceC2668m0, String str, Object[] objArr) {
        return new x0(interfaceC2668m0, str, objArr);
    }

    public static <ContainingType extends InterfaceC2668m0, Type> H newRepeatedGeneratedExtension(ContainingType containingtype, InterfaceC2668m0 interfaceC2668m0, O o3, int i10, V0 v02, boolean z5, Class cls) {
        return new H(containingtype, Collections.EMPTY_LIST, interfaceC2668m0, new G(o3, i10, v02, true, z5));
    }

    public static <ContainingType extends InterfaceC2668m0, Type> H newSingularGeneratedExtension(ContainingType containingtype, Type type, InterfaceC2668m0 interfaceC2668m0, O o3, int i10, V0 v02, Class cls) {
        return new H(containingtype, type, interfaceC2668m0, new G(o3, i10, v02, false, false));
    }

    public static <T extends J> T parseDelimitedFrom(T t9, InputStream inputStream) throws W {
        T t10 = (T) c(t9, inputStream, C2688x.a());
        b(t10);
        return t10;
    }

    public static <T extends J> T parseFrom(T t9, ByteBuffer byteBuffer, C2688x c2688x) throws W {
        AbstractC2671o f6;
        if (byteBuffer.hasArray()) {
            f6 = AbstractC2671o.f(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining(), false);
        } else if (byteBuffer.isDirect() && C2669n.D()) {
            f6 = new C2669n(byteBuffer, false);
        } else {
            int remaining = byteBuffer.remaining();
            byte[] bArr = new byte[remaining];
            byteBuffer.duplicate().get(bArr);
            f6 = AbstractC2671o.f(bArr, 0, remaining, true);
        }
        T t10 = (T) parseFrom(t9, f6, c2688x);
        b(t10);
        return t10;
    }

    public static <T extends J> T parsePartialFrom(T t9, AbstractC2671o abstractC2671o, C2688x c2688x) throws W {
        T t10 = (T) t9.newMutableInstance();
        try {
            C2685v0 c2685v0 = C2685v0.f33528c;
            c2685v0.getClass();
            y0 a2 = c2685v0.a(t10.getClass());
            C2673p c2673p = abstractC2671o.f33490b;
            if (c2673p == null) {
                c2673p = new C2673p(abstractC2671o);
            }
            a2.g(t10, c2673p, c2688x);
            a2.a(t10);
            return t10;
        } catch (D0 e10) {
            throw new W(e10.getMessage());
        } catch (W e11) {
            if (e11.f33415a) {
                throw new W(e11.getMessage(), e11);
            }
            throw e11;
        } catch (IOException e12) {
            if (e12.getCause() instanceof W) {
                throw ((W) e12.getCause());
            }
            throw new W(e12.getMessage(), e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof W) {
                throw ((W) e13.getCause());
            }
            throw e13;
        }
    }

    public static <T extends J> void registerDefaultInstance(Class<T> cls, T t9) {
        t9.markImmutable();
        defaultInstanceMap.put(cls, t9);
    }

    public Object buildMessageInfo() throws Exception {
        return dynamicMethod(I.f33386c);
    }

    public void clearMemoizedHashCode() {
        this.memoizedHashCode = 0;
    }

    public void clearMemoizedSerializedSize() {
        setMemoizedSerializedSize(Integer.MAX_VALUE);
    }

    public int computeHashCode() {
        C2685v0 c2685v0 = C2685v0.f33528c;
        c2685v0.getClass();
        return c2685v0.a(getClass()).h(this);
    }

    public final <MessageType extends J, BuilderType extends E> BuilderType createBuilder() {
        return (BuilderType) dynamicMethod(I.f33388e);
    }

    public Object dynamicMethod(I i10, Object obj) {
        return dynamicMethod(i10, obj, null);
    }

    public abstract Object dynamicMethod(I i10, Object obj, Object obj2);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C2685v0 c2685v0 = C2685v0.f33528c;
        c2685v0.getClass();
        return c2685v0.a(getClass()).j(this, (J) obj);
    }

    public int getMemoizedHashCode() {
        return this.memoizedHashCode;
    }

    public int getMemoizedSerializedSize() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    public final InterfaceC2681t0 getParserForType() {
        return (InterfaceC2681t0) dynamicMethod(I.f33390g);
    }

    @Override // com.google.protobuf.AbstractC2647c
    public int getSerializedSize(y0 y0Var) {
        int i10;
        int i11;
        if (isMutable()) {
            if (y0Var == null) {
                C2685v0 c2685v0 = C2685v0.f33528c;
                c2685v0.getClass();
                i11 = c2685v0.a(getClass()).i(this);
            } else {
                i11 = y0Var.i(this);
            }
            if (i11 >= 0) {
                return i11;
            }
            throw new IllegalStateException(j0.f.f(i11, "serialized size must be non-negative, was "));
        }
        if (getMemoizedSerializedSize() != Integer.MAX_VALUE) {
            return getMemoizedSerializedSize();
        }
        if (y0Var == null) {
            C2685v0 c2685v02 = C2685v0.f33528c;
            c2685v02.getClass();
            i10 = c2685v02.a(getClass()).i(this);
        } else {
            i10 = y0Var.i(this);
        }
        setMemoizedSerializedSize(i10);
        return i10;
    }

    public int hashCode() {
        if (isMutable()) {
            return computeHashCode();
        }
        if (hashCodeIsNotMemoized()) {
            setMemoizedHashCode(computeHashCode());
        }
        return getMemoizedHashCode();
    }

    public boolean hashCodeIsNotMemoized() {
        return getMemoizedHashCode() == 0;
    }

    public final boolean isInitialized() {
        return isInitialized(this, true);
    }

    public boolean isMutable() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public void makeImmutable() {
        C2685v0 c2685v0 = C2685v0.f33528c;
        c2685v0.getClass();
        c2685v0.a(getClass()).a(this);
        markImmutable();
    }

    public void markImmutable() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public void mergeLengthDelimitedField(int i10, AbstractC2663k abstractC2663k) {
        if (this.unknownFields == F0.f33373f) {
            this.unknownFields = new F0();
        }
        F0 f02 = this.unknownFields;
        f02.a();
        if (i10 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        f02.f(B0.W(i10, 2), abstractC2663k);
    }

    public final void mergeUnknownFields(F0 f02) {
        this.unknownFields = F0.e(this.unknownFields, f02);
    }

    public void mergeVarintField(int i10, int i11) {
        if (this.unknownFields == F0.f33373f) {
            this.unknownFields = new F0();
        }
        F0 f02 = this.unknownFields;
        f02.a();
        if (i10 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        f02.f(B0.W(i10, 0), Long.valueOf(i11));
    }

    public J newMutableInstance() {
        return (J) dynamicMethod(I.f33387d);
    }

    public boolean parseUnknownField(int i10, AbstractC2671o abstractC2671o) throws IOException {
        if (B0.U(i10) == 4) {
            return false;
        }
        if (this.unknownFields == F0.f33373f) {
            this.unknownFields = new F0();
        }
        return this.unknownFields.d(i10, abstractC2671o);
    }

    public void setMemoizedHashCode(int i10) {
        this.memoizedHashCode = i10;
    }

    public void setMemoizedSerializedSize(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException(j0.f.f(i10, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i10 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
    }

    public String toString() {
        String obj = super.toString();
        char[] cArr = AbstractC2672o0.f33491a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(obj);
        AbstractC2672o0.c(this, sb2, 0);
        return sb2.toString();
    }

    @Override // com.google.protobuf.InterfaceC2668m0
    public void writeTo(AbstractC2680t abstractC2680t) throws IOException {
        C2685v0 c2685v0 = C2685v0.f33528c;
        c2685v0.getClass();
        c2685v0.a(getClass()).e(this, C2111q.i(abstractC2680t));
    }

    public static final <T extends J> boolean isInitialized(T t9, boolean z5) {
        byte byteValue = ((Byte) t9.dynamicMethod(I.f33384a)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        C2685v0 c2685v0 = C2685v0.f33528c;
        c2685v0.getClass();
        boolean b7 = c2685v0.a(t9.getClass()).b(t9);
        if (z5) {
            t9.dynamicMethod(I.f33385b, b7 ? t9 : null);
        }
        return b7;
    }

    public final <MessageType extends J, BuilderType extends E> BuilderType createBuilder(MessageType messagetype) {
        return (BuilderType) createBuilder().mergeFrom((J) messagetype);
    }

    public Object dynamicMethod(I i10) {
        return dynamicMethod(i10, null, null);
    }

    @Override // com.google.protobuf.InterfaceC2670n0
    public final J getDefaultInstanceForType() {
        return (J) dynamicMethod(I.f33389f);
    }

    @Override // com.google.protobuf.InterfaceC2668m0
    public final E newBuilderForType() {
        return (E) dynamicMethod(I.f33388e);
    }

    /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] */
    public final E m30toBuilder() {
        return ((E) dynamicMethod(I.f33388e)).mergeFrom(this);
    }

    public static T mutableCopy(T t9) {
        int size = t9.size();
        return ((C2650d0) t9).i(size == 0 ? 10 : size * 2);
    }

    public static <T extends J> T parseDelimitedFrom(T t9, InputStream inputStream, C2688x c2688x) throws W {
        T t10 = (T) c(t9, inputStream, c2688x);
        b(t10);
        return t10;
    }

    public static Q mutableCopy(Q q5) {
        int size = q5.size();
        return ((C) q5).i(size == 0 ? 10 : size * 2);
    }

    public static M mutableCopy(M m) {
        int size = m.size();
        return ((C2682u) m).i(size == 0 ? 10 : size * 2);
    }

    public static L mutableCopy(L l10) {
        int size = l10.size();
        return ((C2653f) l10).i(size == 0 ? 10 : size * 2);
    }

    public static <E> U mutableCopy(U u) {
        int size = u.size();
        return u.i(size == 0 ? 10 : size * 2);
    }

    public static <T extends J> T parseFrom(T t9, ByteBuffer byteBuffer) throws W {
        return (T) parseFrom(t9, byteBuffer, C2688x.a());
    }

    public static <T extends J> T parseFrom(T t9, AbstractC2663k abstractC2663k) throws W {
        T t10 = (T) parseFrom(t9, abstractC2663k, C2688x.a());
        b(t10);
        return t10;
    }

    public static <T extends J> T parseFrom(T t9, AbstractC2663k abstractC2663k, C2688x c2688x) throws W {
        AbstractC2671o x10 = abstractC2663k.x();
        T t10 = (T) parsePartialFrom(t9, x10, c2688x);
        x10.a(0);
        b(t10);
        return t10;
    }

    public static <T extends J> T parseFrom(T t9, byte[] bArr) throws W {
        T t10 = (T) d(t9, bArr, 0, bArr.length, C2688x.a());
        b(t10);
        return t10;
    }

    public static <T extends J> T parseFrom(T t9, byte[] bArr, C2688x c2688x) throws W {
        T t10 = (T) d(t9, bArr, 0, bArr.length, c2688x);
        b(t10);
        return t10;
    }

    @Override // com.google.protobuf.InterfaceC2668m0
    public int getSerializedSize() {
        return getSerializedSize(null);
    }

    public static <T extends J> T parseFrom(T t9, InputStream inputStream) throws W {
        T t10 = (T) parsePartialFrom(t9, AbstractC2671o.g(inputStream), C2688x.a());
        b(t10);
        return t10;
    }

    public static <T extends J> T parsePartialFrom(T t9, AbstractC2671o abstractC2671o) throws W {
        return (T) parsePartialFrom(t9, abstractC2671o, C2688x.a());
    }

    public static <T extends J> T parseFrom(T t9, InputStream inputStream, C2688x c2688x) throws W {
        T t10 = (T) parsePartialFrom(t9, AbstractC2671o.g(inputStream), c2688x);
        b(t10);
        return t10;
    }

    public static <T extends J> T parseFrom(T t9, AbstractC2671o abstractC2671o) throws W {
        return (T) parseFrom(t9, abstractC2671o, C2688x.a());
    }

    public static <T extends J> T parseFrom(T t9, AbstractC2671o abstractC2671o, C2688x c2688x) throws W {
        T t10 = (T) parsePartialFrom(t9, abstractC2671o, c2688x);
        b(t10);
        return t10;
    }
}
