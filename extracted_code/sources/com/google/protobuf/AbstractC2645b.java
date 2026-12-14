package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.google.protobuf.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2645b implements InterfaceC2666l0 {
    @Deprecated
    public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        addAll((Iterable) iterable, (List) collection);
    }

    public static D0 newUninitializedMessageException(InterfaceC2668m0 interfaceC2668m0) {
        return new D0();
    }

    public final String a() {
        return "Reading " + getClass().getName() + " from a ByteString threw an IOException (should never happen).";
    }

    public abstract AbstractC2645b internalMergeFrom(AbstractC2647c abstractC2647c);

    public boolean mergeDelimitedFrom(InputStream inputStream, C2688x c2688x) throws IOException {
        int read = inputStream.read();
        if (read == -1) {
            return false;
        }
        m36mergeFrom((InputStream) new C2643a(AbstractC2671o.s(read, inputStream), inputStream), c2688x);
        return true;
    }

    /* renamed from: mergeFrom */
    public abstract AbstractC2645b m27mergeFrom(AbstractC2671o abstractC2671o, C2688x c2688x);

    /* renamed from: mergeFrom */
    public abstract AbstractC2645b m28mergeFrom(byte[] bArr, int i10, int i11);

    /* renamed from: mergeFrom */
    public abstract AbstractC2645b m29mergeFrom(byte[] bArr, int i10, int i11, C2688x c2688x);

    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        Charset charset = V.f33406a;
        iterable.getClass();
        if (iterable instanceof Z) {
            List e10 = ((Z) iterable).e();
            Z z5 = (Z) list;
            int size = list.size();
            for (Object obj : e10) {
                if (obj == null) {
                    String str = "Element at index " + (z5.size() - size) + " is null.";
                    for (int size2 = z5.size() - 1; size2 >= size; size2--) {
                        z5.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof AbstractC2663k) {
                    z5.p((AbstractC2663k) obj);
                } else {
                    z5.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof InterfaceC2683u0) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size3 = list.size();
        for (T t9 : iterable) {
            if (t9 == null) {
                String str2 = "Element at index " + (list.size() - size3) + " is null.";
                for (int size4 = list.size() - 1; size4 >= size3; size4--) {
                    list.remove(size4);
                }
                throw new NullPointerException(str2);
            }
            list.add(t9);
        }
    }

    public boolean mergeDelimitedFrom(InputStream inputStream) throws IOException {
        return mergeDelimitedFrom(inputStream, C2688x.a());
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC2645b m34mergeFrom(AbstractC2671o abstractC2671o) throws IOException {
        return m27mergeFrom(abstractC2671o, C2688x.a());
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC2645b m31mergeFrom(AbstractC2663k abstractC2663k) throws W {
        try {
            AbstractC2671o x10 = abstractC2663k.x();
            m34mergeFrom(x10);
            x10.a(0);
            return this;
        } catch (W e10) {
            throw e10;
        } catch (IOException e11) {
            throw new RuntimeException(a(), e11);
        }
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC2645b m32mergeFrom(AbstractC2663k abstractC2663k, C2688x c2688x) throws W {
        try {
            AbstractC2671o x10 = abstractC2663k.x();
            m27mergeFrom(x10, c2688x);
            x10.a(0);
            return this;
        } catch (W e10) {
            throw e10;
        } catch (IOException e11) {
            throw new RuntimeException(a(), e11);
        }
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC2645b m37mergeFrom(byte[] bArr) throws W {
        return m28mergeFrom(bArr, 0, bArr.length);
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC2645b m38mergeFrom(byte[] bArr, C2688x c2688x) throws W {
        return m29mergeFrom(bArr, 0, bArr.length, c2688x);
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC2645b m35mergeFrom(InputStream inputStream) throws IOException {
        AbstractC2671o g8 = AbstractC2671o.g(inputStream);
        m34mergeFrom(g8);
        g8.a(0);
        return this;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC2645b m36mergeFrom(InputStream inputStream, C2688x c2688x) throws IOException {
        AbstractC2671o g8 = AbstractC2671o.g(inputStream);
        m27mergeFrom(g8, c2688x);
        g8.a(0);
        return this;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC2645b m33mergeFrom(InterfaceC2668m0 interfaceC2668m0) {
        if (getDefaultInstanceForType().getClass().isInstance(interfaceC2668m0)) {
            return internalMergeFrom((AbstractC2647c) interfaceC2668m0);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }
}
