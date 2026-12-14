package io.sentry;

/* loaded from: classes.dex */
public interface ISpan {
    SentryTraceHeader a();

    void addFeatureFlag(String str, Boolean bool);

    ISpan b(String str, N0 n02, Instrumenter instrumenter);

    boolean c();

    void f(String str);

    void finish();

    String getDescription();

    B1 getStatus();

    ISpan h(String str, String str2, N0 n02, Instrumenter instrumenter, A6.c cVar);

    void i(String str, Number number);

    boolean isNoOp();

    TraceContext j();

    void k(String str, Object obj);

    void l(B1 b12);

    BaggageHeader m();

    void n();

    void q(String str, Long l10, U u);

    z1 r();

    N0 s();

    void t(B1 b12, N0 n02);

    N0 u();
}
