package Gl;

import Vl.InterfaceC1021l;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class J extends Reader {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1021l f5864a;

    /* renamed from: b, reason: collision with root package name */
    public final Charset f5865b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f5866c;

    /* renamed from: d, reason: collision with root package name */
    public InputStreamReader f5867d;

    public J(InterfaceC1021l source, Charset charset) {
        Intrinsics.d(source, "source");
        Intrinsics.d(charset, "charset");
        this.f5864a = source;
        this.f5865b = charset;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Unit unit;
        this.f5866c = true;
        InputStreamReader inputStreamReader = this.f5867d;
        if (inputStreamReader != null) {
            inputStreamReader.close();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.f5864a.close();
        }
    }

    @Override // java.io.Reader
    public final int read(char[] cbuf, int i10, int i11) {
        Intrinsics.d(cbuf, "cbuf");
        if (this.f5866c) {
            throw new IOException("Stream closed");
        }
        InputStreamReader inputStreamReader = this.f5867d;
        if (inputStreamReader == null) {
            InterfaceC1021l interfaceC1021l = this.f5864a;
            inputStreamReader = new InputStreamReader(interfaceC1021l.q2(), Hl.b.s(interfaceC1021l, this.f5865b));
            this.f5867d = inputStreamReader;
        }
        return inputStreamReader.read(cbuf, i10, i11);
    }
}
