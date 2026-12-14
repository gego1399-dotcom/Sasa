package com.google.protobuf;

import java.io.IOException;

/* loaded from: classes.dex */
public abstract class E extends AbstractC2645b {
    private final J defaultInstance;
    protected J instance;

    public E(J j10) {
        this.defaultInstance = j10;
        if (j10.isMutable()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.instance = j10.newMutableInstance();
    }

    public final void copyOnWrite() {
        if (this.instance.isMutable()) {
            return;
        }
        copyOnWriteInternal();
    }

    public void copyOnWriteInternal() {
        J newMutableInstance = this.defaultInstance.newMutableInstance();
        J j10 = this.instance;
        C2685v0 c2685v0 = C2685v0.f33528c;
        c2685v0.getClass();
        c2685v0.a(newMutableInstance.getClass()).d(newMutableInstance, j10);
        this.instance = newMutableInstance;
    }

    public final boolean isInitialized() {
        return J.isInitialized(this.instance, false);
    }

    /* renamed from: build, reason: merged with bridge method [inline-methods] */
    public final J m22build() {
        J buildPartial = buildPartial();
        if (buildPartial.isInitialized()) {
            return buildPartial;
        }
        throw AbstractC2645b.newUninitializedMessageException(buildPartial);
    }

    @Override // com.google.protobuf.InterfaceC2666l0
    public J buildPartial() {
        if (!this.instance.isMutable()) {
            return this.instance;
        }
        this.instance.makeImmutable();
        return this.instance;
    }

    /* renamed from: clear, reason: merged with bridge method [inline-methods] */
    public final E m23clear() {
        if (this.defaultInstance.isMutable()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.instance = this.defaultInstance.newMutableInstance();
        return this;
    }

    @Override // com.google.protobuf.InterfaceC2670n0
    public J getDefaultInstanceForType() {
        return this.defaultInstance;
    }

    @Override // com.google.protobuf.AbstractC2645b
    public E internalMergeFrom(J j10) {
        return mergeFrom(j10);
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public E m26clone() {
        E newBuilderForType = getDefaultInstanceForType().newBuilderForType();
        newBuilderForType.instance = buildPartial();
        return newBuilderForType;
    }

    public E mergeFrom(J j10) {
        if (getDefaultInstanceForType().equals(j10)) {
            return this;
        }
        copyOnWrite();
        J j11 = this.instance;
        C2685v0 c2685v0 = C2685v0.f33528c;
        c2685v0.getClass();
        c2685v0.a(j11.getClass()).d(j11, j10);
        return this;
    }

    @Override // com.google.protobuf.AbstractC2645b
    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public E m29mergeFrom(byte[] bArr, int i10, int i11, C2688x c2688x) throws W {
        copyOnWrite();
        try {
            C2685v0 c2685v0 = C2685v0.f33528c;
            J j10 = this.instance;
            c2685v0.getClass();
            c2685v0.a(j10.getClass()).f(this.instance, bArr, i10, i10 + i11, new com.google.android.gms.internal.auth.P(c2688x));
            return this;
        } catch (W e10) {
            throw e10;
        } catch (IOException e11) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e11);
        } catch (IndexOutOfBoundsException unused) {
            throw W.g();
        }
    }

    @Override // com.google.protobuf.AbstractC2645b
    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public E m28mergeFrom(byte[] bArr, int i10, int i11) throws W {
        return m29mergeFrom(bArr, i10, i11, C2688x.a());
    }

    @Override // com.google.protobuf.AbstractC2645b
    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public E m27mergeFrom(AbstractC2671o abstractC2671o, C2688x c2688x) throws IOException {
        copyOnWrite();
        try {
            C2685v0 c2685v0 = C2685v0.f33528c;
            J j10 = this.instance;
            c2685v0.getClass();
            y0 a2 = c2685v0.a(j10.getClass());
            J j11 = this.instance;
            C2673p c2673p = abstractC2671o.f33490b;
            if (c2673p == null) {
                c2673p = new C2673p(abstractC2671o);
            }
            a2.g(j11, c2673p, c2688x);
            return this;
        } catch (RuntimeException e10) {
            if (e10.getCause() instanceof IOException) {
                throw ((IOException) e10.getCause());
            }
            throw e10;
        }
    }
}
