package com.shakebugs.shake.internal;

import B.C0127b0;
import B.C0134f;
import D.C0231d;
import Em.InterfaceC0301f;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.shakebugs.shake.chat.ChatNotification;
import com.shakebugs.shake.internal.data.api.models.ApiChatMessage;
import com.shakebugs.shake.internal.data.api.models.ApiTicket;
import com.shakebugs.shake.internal.data.api.models.FetchTicketsResponse;
import com.shakebugs.shake.internal.data.db.models.DbChatMessage;
import com.shakebugs.shake.internal.data.db.models.DbTicket;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.report.ReportType;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class o9 implements n9 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2758k1 f40908a;

    /* renamed from: b, reason: collision with root package name */
    private final v7 f40909b;

    /* renamed from: c, reason: collision with root package name */
    private final j9 f40910c;

    public static final class c implements InterfaceC3447i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3447i f40911a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ o9 f40912b;

        public static final class a implements InterfaceC3448j {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3448j f40913a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ o9 f40914b;

            /* renamed from: com.shakebugs.shake.internal.o9$c$a$a, reason: collision with other inner class name */
            public static final class C0018a extends Cj.c {

                /* renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f40915a;

                /* renamed from: b, reason: collision with root package name */
                int f40916b;

                public C0018a(Continuation continuation) {
                    super(continuation);
                }

                @Override // Cj.a
                public final Object invokeSuspend(Object obj) {
                    this.f40915a = obj;
                    this.f40916b |= LinearLayoutManager.INVALID_OFFSET;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC3448j interfaceC3448j, o9 o9Var) {
                this.f40913a = interfaceC3448j;
                this.f40914b = o9Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // gl.InterfaceC3448j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof com.shakebugs.shake.internal.o9.c.a.C0018a
                    if (r0 == 0) goto L13
                    r0 = r7
                    com.shakebugs.shake.internal.o9$c$a$a r0 = (com.shakebugs.shake.internal.o9.c.a.C0018a) r0
                    int r1 = r0.f40916b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f40916b = r1
                    goto L18
                L13:
                    com.shakebugs.shake.internal.o9$c$a$a r0 = new com.shakebugs.shake.internal.o9$c$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f40915a
                    java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
                    int r2 = r0.f40916b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.a(r7)
                    goto L50
                L29:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L31:
                    kotlin.ResultKt.a(r7)
                    gl.j r7 = r5.f40913a
                    java.util.List r6 = (java.util.List) r6
                    com.shakebugs.shake.internal.o9 r2 = r5.f40914b
                    com.shakebugs.shake.internal.j9 r2 = com.shakebugs.shake.internal.o9.c(r2)
                    java.lang.String r4 = "it"
                    kotlin.jvm.internal.Intrinsics.c(r6, r4)
                    java.util.List r6 = r2.d(r6)
                    r0.f40916b = r3
                    java.lang.Object r6 = r7.emit(r6, r0)
                    if (r6 != r1) goto L50
                    return r1
                L50:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.o9.c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public c(InterfaceC3447i interfaceC3447i, o9 o9Var) {
            this.f40911a = interfaceC3447i;
            this.f40912b = o9Var;
        }

        @Override // gl.InterfaceC3447i
        public Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
            Object collect = this.f40911a.collect(new a(interfaceC3448j, this.f40912b), continuation);
            return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
        }
    }

    public static final class d implements InterfaceC3447i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3447i f40918a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ o9 f40919b;

        public static final class a implements InterfaceC3448j {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3448j f40920a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ o9 f40921b;

            /* renamed from: com.shakebugs.shake.internal.o9$d$a$a, reason: collision with other inner class name */
            public static final class C0019a extends Cj.c {

                /* renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f40922a;

                /* renamed from: b, reason: collision with root package name */
                int f40923b;

                public C0019a(Continuation continuation) {
                    super(continuation);
                }

                @Override // Cj.a
                public final Object invokeSuspend(Object obj) {
                    this.f40922a = obj;
                    this.f40923b |= LinearLayoutManager.INVALID_OFFSET;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC3448j interfaceC3448j, o9 o9Var) {
                this.f40920a = interfaceC3448j;
                this.f40921b = o9Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // gl.InterfaceC3448j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof com.shakebugs.shake.internal.o9.d.a.C0019a
                    if (r0 == 0) goto L13
                    r0 = r7
                    com.shakebugs.shake.internal.o9$d$a$a r0 = (com.shakebugs.shake.internal.o9.d.a.C0019a) r0
                    int r1 = r0.f40923b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f40923b = r1
                    goto L18
                L13:
                    com.shakebugs.shake.internal.o9$d$a$a r0 = new com.shakebugs.shake.internal.o9$d$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f40922a
                    java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
                    int r2 = r0.f40923b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.a(r7)
                    goto L50
                L29:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L31:
                    kotlin.ResultKt.a(r7)
                    gl.j r7 = r5.f40920a
                    java.util.List r6 = (java.util.List) r6
                    com.shakebugs.shake.internal.o9 r2 = r5.f40921b
                    com.shakebugs.shake.internal.j9 r2 = com.shakebugs.shake.internal.o9.c(r2)
                    java.lang.String r4 = "it"
                    kotlin.jvm.internal.Intrinsics.c(r6, r4)
                    java.util.List r6 = r2.d(r6)
                    r0.f40923b = r3
                    java.lang.Object r6 = r7.emit(r6, r0)
                    if (r6 != r1) goto L50
                    return r1
                L50:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.o9.d.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public d(InterfaceC3447i interfaceC3447i, o9 o9Var) {
            this.f40918a = interfaceC3447i;
            this.f40919b = o9Var;
        }

        @Override // gl.InterfaceC3447i
        public Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
            Object collect = this.f40918a.collect(new a(interfaceC3448j, this.f40919b), continuation);
            return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
        }
    }

    public static final class e implements InterfaceC3447i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3447i f40925a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ o9 f40926b;

        public static final class a implements InterfaceC3448j {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3448j f40927a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ o9 f40928b;

            /* renamed from: com.shakebugs.shake.internal.o9$e$a$a, reason: collision with other inner class name */
            public static final class C0020a extends Cj.c {

                /* renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f40929a;

                /* renamed from: b, reason: collision with root package name */
                int f40930b;

                public C0020a(Continuation continuation) {
                    super(continuation);
                }

                @Override // Cj.a
                public final Object invokeSuspend(Object obj) {
                    this.f40929a = obj;
                    this.f40930b |= LinearLayoutManager.INVALID_OFFSET;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC3448j interfaceC3448j, o9 o9Var) {
                this.f40927a = interfaceC3448j;
                this.f40928b = o9Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // gl.InterfaceC3448j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof com.shakebugs.shake.internal.o9.e.a.C0020a
                    if (r0 == 0) goto L13
                    r0 = r7
                    com.shakebugs.shake.internal.o9$e$a$a r0 = (com.shakebugs.shake.internal.o9.e.a.C0020a) r0
                    int r1 = r0.f40930b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f40930b = r1
                    goto L18
                L13:
                    com.shakebugs.shake.internal.o9$e$a$a r0 = new com.shakebugs.shake.internal.o9$e$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f40929a
                    java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
                    int r2 = r0.f40930b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.a(r7)
                    goto L50
                L29:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L31:
                    kotlin.ResultKt.a(r7)
                    gl.j r7 = r5.f40927a
                    java.util.List r6 = (java.util.List) r6
                    com.shakebugs.shake.internal.o9 r2 = r5.f40928b
                    com.shakebugs.shake.internal.j9 r2 = com.shakebugs.shake.internal.o9.c(r2)
                    java.lang.String r4 = "it"
                    kotlin.jvm.internal.Intrinsics.c(r6, r4)
                    java.util.List r6 = r2.e(r6)
                    r0.f40930b = r3
                    java.lang.Object r6 = r7.emit(r6, r0)
                    if (r6 != r1) goto L50
                    return r1
                L50:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.o9.e.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public e(InterfaceC3447i interfaceC3447i, o9 o9Var) {
            this.f40925a = interfaceC3447i;
            this.f40926b = o9Var;
        }

        @Override // gl.InterfaceC3447i
        public Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
            Object collect = this.f40925a.collect(new a(interfaceC3448j, this.f40926b), continuation);
            return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
        }
    }

    public static final class f implements InterfaceC3447i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3447i f40932a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ o9 f40933b;

        public static final class a implements InterfaceC3448j {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3448j f40934a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ o9 f40935b;

            /* renamed from: com.shakebugs.shake.internal.o9$f$a$a, reason: collision with other inner class name */
            public static final class C0021a extends Cj.c {

                /* renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f40936a;

                /* renamed from: b, reason: collision with root package name */
                int f40937b;

                public C0021a(Continuation continuation) {
                    super(continuation);
                }

                @Override // Cj.a
                public final Object invokeSuspend(Object obj) {
                    this.f40936a = obj;
                    this.f40937b |= LinearLayoutManager.INVALID_OFFSET;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC3448j interfaceC3448j, o9 o9Var) {
                this.f40934a = interfaceC3448j;
                this.f40935b = o9Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // gl.InterfaceC3448j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof com.shakebugs.shake.internal.o9.f.a.C0021a
                    if (r0 == 0) goto L13
                    r0 = r7
                    com.shakebugs.shake.internal.o9$f$a$a r0 = (com.shakebugs.shake.internal.o9.f.a.C0021a) r0
                    int r1 = r0.f40937b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f40937b = r1
                    goto L18
                L13:
                    com.shakebugs.shake.internal.o9$f$a$a r0 = new com.shakebugs.shake.internal.o9$f$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f40936a
                    java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
                    int r2 = r0.f40937b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.a(r7)
                    goto L8b
                L29:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L31:
                    kotlin.ResultKt.a(r7)
                    gl.j r7 = r5.f40934a
                    com.shakebugs.shake.internal.data.db.models.DbTicket r6 = (com.shakebugs.shake.internal.data.db.models.DbTicket) r6
                    com.shakebugs.shake.internal.o9 r2 = r5.f40935b
                    com.shakebugs.shake.internal.j9 r2 = com.shakebugs.shake.internal.o9.c(r2)
                    java.lang.String r4 = "it"
                    kotlin.jvm.internal.Intrinsics.c(r6, r4)
                    com.shakebugs.shake.internal.domain.models.Ticket r6 = r2.a(r6)
                    com.shakebugs.shake.internal.o9 r2 = r5.f40935b
                    com.shakebugs.shake.internal.k1 r2 = com.shakebugs.shake.internal.o9.b(r2)
                    java.lang.String r4 = r6.getId()
                    java.util.List r2 = r2.d(r4)
                    java.lang.String r4 = "db.getChatMessages(ticket.id)"
                    kotlin.jvm.internal.Intrinsics.c(r2, r4)
                    boolean r4 = r2 instanceof java.util.Collection
                    if (r4 == 0) goto L65
                    boolean r4 = r2.isEmpty()
                    if (r4 == 0) goto L65
                    goto L7d
                L65:
                    java.util.Iterator r2 = r2.iterator()
                L69:
                    boolean r4 = r2.hasNext()
                    if (r4 == 0) goto L7d
                    java.lang.Object r4 = r2.next()
                    com.shakebugs.shake.internal.data.db.models.DbChatMessage r4 = (com.shakebugs.shake.internal.data.db.models.DbChatMessage) r4
                    int r4 = r4.getRead()
                    if (r4 != 0) goto L69
                    r2 = r3
                    goto L7e
                L7d:
                    r2 = 0
                L7e:
                    r2 = r2 ^ r3
                    r6.setRead(r2)
                    r0.f40937b = r3
                    java.lang.Object r6 = r7.emit(r6, r0)
                    if (r6 != r1) goto L8b
                    return r1
                L8b:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.o9.f.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public f(InterfaceC3447i interfaceC3447i, o9 o9Var) {
            this.f40932a = interfaceC3447i;
            this.f40933b = o9Var;
        }

        @Override // gl.InterfaceC3447i
        public Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
            Object collect = this.f40932a.collect(new a(interfaceC3448j, this.f40933b), continuation);
            return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
        }
    }

    public static final class g implements InterfaceC3447i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3447i f40939a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ o9 f40940b;

        public static final class a implements InterfaceC3448j {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3448j f40941a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ o9 f40942b;

            /* renamed from: com.shakebugs.shake.internal.o9$g$a$a, reason: collision with other inner class name */
            public static final class C0022a extends Cj.c {

                /* renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f40943a;

                /* renamed from: b, reason: collision with root package name */
                int f40944b;

                public C0022a(Continuation continuation) {
                    super(continuation);
                }

                @Override // Cj.a
                public final Object invokeSuspend(Object obj) {
                    this.f40943a = obj;
                    this.f40944b |= LinearLayoutManager.INVALID_OFFSET;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC3448j interfaceC3448j, o9 o9Var) {
                this.f40941a = interfaceC3448j;
                this.f40942b = o9Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // gl.InterfaceC3448j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof com.shakebugs.shake.internal.o9.g.a.C0022a
                    if (r0 == 0) goto L13
                    r0 = r9
                    com.shakebugs.shake.internal.o9$g$a$a r0 = (com.shakebugs.shake.internal.o9.g.a.C0022a) r0
                    int r1 = r0.f40944b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f40944b = r1
                    goto L18
                L13:
                    com.shakebugs.shake.internal.o9$g$a$a r0 = new com.shakebugs.shake.internal.o9$g$a$a
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.f40943a
                    java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
                    int r2 = r0.f40944b
                    r3 = 1
                    if (r2 == 0) goto L32
                    if (r2 != r3) goto L2a
                    kotlin.ResultKt.a(r9)
                    goto L9d
                L2a:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L32:
                    kotlin.ResultKt.a(r9)
                    gl.j r9 = r7.f40941a
                    java.util.List r8 = (java.util.List) r8
                    com.shakebugs.shake.internal.o9 r2 = r7.f40942b
                    com.shakebugs.shake.internal.j9 r2 = com.shakebugs.shake.internal.o9.c(r2)
                    java.lang.String r4 = "it"
                    kotlin.jvm.internal.Intrinsics.c(r8, r4)
                    java.util.List r8 = r2.f(r8)
                    java.util.Iterator r2 = r8.iterator()
                L4c:
                    boolean r4 = r2.hasNext()
                    if (r4 == 0) goto L94
                    java.lang.Object r4 = r2.next()
                    com.shakebugs.shake.internal.domain.models.Ticket r4 = (com.shakebugs.shake.internal.domain.models.Ticket) r4
                    com.shakebugs.shake.internal.o9 r5 = r7.f40942b
                    com.shakebugs.shake.internal.k1 r5 = com.shakebugs.shake.internal.o9.b(r5)
                    java.lang.String r6 = r4.getId()
                    java.util.List r5 = r5.d(r6)
                    java.lang.String r6 = "db.getChatMessages(ticket.id)"
                    kotlin.jvm.internal.Intrinsics.c(r5, r6)
                    boolean r6 = r5 instanceof java.util.Collection
                    if (r6 == 0) goto L76
                    boolean r6 = r5.isEmpty()
                    if (r6 == 0) goto L76
                    goto L8e
                L76:
                    java.util.Iterator r5 = r5.iterator()
                L7a:
                    boolean r6 = r5.hasNext()
                    if (r6 == 0) goto L8e
                    java.lang.Object r6 = r5.next()
                    com.shakebugs.shake.internal.data.db.models.DbChatMessage r6 = (com.shakebugs.shake.internal.data.db.models.DbChatMessage) r6
                    int r6 = r6.getRead()
                    if (r6 != 0) goto L7a
                    r5 = r3
                    goto L8f
                L8e:
                    r5 = 0
                L8f:
                    r5 = r5 ^ r3
                    r4.setRead(r5)
                    goto L4c
                L94:
                    r0.f40944b = r3
                    java.lang.Object r8 = r9.emit(r8, r0)
                    if (r8 != r1) goto L9d
                    return r1
                L9d:
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.o9.g.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public g(InterfaceC3447i interfaceC3447i, o9 o9Var) {
            this.f40939a = interfaceC3447i;
            this.f40940b = o9Var;
        }

        @Override // gl.InterfaceC3447i
        public Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
            Object collect = this.f40939a.collect(new a(interfaceC3448j, this.f40940b), continuation);
            return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
        }
    }

    public o9(InterfaceC2758k1 db2, v7 api, j9 mapper) {
        Intrinsics.d(db2, "db");
        Intrinsics.d(api, "api");
        Intrinsics.d(mapper, "mapper");
        this.f40908a = db2;
        this.f40909b = api;
        this.f40910c = mapper;
    }

    @Override // com.shakebugs.shake.internal.n9
    public InterfaceC3447i d() {
        InterfaceC3447i d7 = this.f40908a.d();
        Intrinsics.c(d7, "db.observeTickets()");
        g gVar = new g(d7, this);
        C4061e c4061e = dl.W.f42970a;
        return gl.a0.p(gVar, ExecutorC4060d.f50774b);
    }

    @Override // com.shakebugs.shake.internal.n9
    public Object e(Continuation continuation) {
        this.f40908a.o();
        return Unit.INSTANCE;
    }

    @Override // com.shakebugs.shake.internal.n9
    public InterfaceC0301f b(File crashFile) {
        Intrinsics.d(crashFile, "crashFile");
        return this.f40909b.a(r4.f41023a.a(crashFile));
    }

    @Override // com.shakebugs.shake.internal.n9
    public InterfaceC3447i c() {
        InterfaceC3447i c2 = this.f40908a.c();
        Intrinsics.c(c2, "db.observeChatMessages()");
        c cVar = new c(c2, this);
        C4061e c4061e = dl.W.f42970a;
        return gl.a0.p(cVar, ExecutorC4060d.f50774b);
    }

    @Override // com.shakebugs.shake.internal.n9
    public Object b(String str, String str2, Continuation continuation) {
        C4061e c4061e = dl.W.f42970a;
        Object C9 = dl.J.C(ExecutorC4060d.f50774b, new O1(this, str2, str, null, 0), continuation);
        return C9 == Bj.h.getCOROUTINE_SUSPENDED() ? C9 : Unit.INSTANCE;
    }

    @Override // com.shakebugs.shake.internal.n9
    public Object d(Continuation continuation) {
        this.f40908a.t();
        return Unit.INSTANCE;
    }

    @Override // com.shakebugs.shake.internal.n9
    public Object a(String str, long j10, Continuation continuation) {
        C4061e c4061e = dl.W.f42970a;
        return dl.J.C(ExecutorC4060d.f50774b, new C0231d(j10, this, str, (Continuation) null, 13), continuation);
    }

    @Override // com.shakebugs.shake.internal.n9
    public Object b(String str, Continuation continuation) {
        C4061e c4061e = dl.W.f42970a;
        Object C9 = dl.J.C(ExecutorC4060d.f50774b, new C0127b0((Object) this, str, (Continuation) null, 21), continuation);
        return C9 == Bj.h.getCOROUTINE_SUSPENDED() ? C9 : Unit.INSTANCE;
    }

    @Override // com.shakebugs.shake.internal.n9
    public Object c(Continuation continuation) {
        return Boolean.valueOf(this.f40908a.h() != null ? !r1.isEmpty() : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str) {
        try {
            List chatMessages = this.f40908a.d(str);
            Intrinsics.c(chatMessages, "chatMessages");
            DbChatMessage dbChatMessage = (DbChatMessage) CollectionsKt.W(chatMessages);
            if (dbChatMessage != null) {
                this.f40908a.a(str, dbChatMessage.getTimestamp());
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.shakebugs.shake.internal.n9
    public InterfaceC0301f a(ShakeReport shakeReport) {
        Intrinsics.d(shakeReport, "shakeReport");
        String reportType = shakeReport.getReportType();
        if (reportType == null) {
            return null;
        }
        if (ReportType.isFeedbackReport(reportType)) {
            return this.f40909b.b(shakeReport);
        }
        if (ReportType.isCrashReport(reportType)) {
            return this.f40909b.a(shakeReport);
        }
        return null;
    }

    @Override // com.shakebugs.shake.internal.n9
    public InterfaceC3447i b(String ticketId) {
        Intrinsics.d(ticketId, "ticketId");
        InterfaceC3447i b7 = this.f40908a.b(ticketId);
        Intrinsics.c(b7, "db.observeChatMessages(ticketId)");
        d dVar = new d(b7, this);
        C4061e c4061e = dl.W.f42970a;
        return gl.a0.p(dVar, ExecutorC4060d.f50774b);
    }

    @Override // com.shakebugs.shake.internal.n9
    public InterfaceC0301f a(File file) {
        Intrinsics.d(file, "file");
        return this.f40909b.b(r4.f41023a.a(file));
    }

    @Override // com.shakebugs.shake.internal.n9
    public InterfaceC3447i b() {
        InterfaceC3447i b7 = this.f40908a.b();
        Intrinsics.c(b7, "db.observeChatParticipants()");
        e eVar = new e(b7, this);
        C4061e c4061e = dl.W.f42970a;
        return gl.a0.p(eVar, ExecutorC4060d.f50774b);
    }

    @Override // com.shakebugs.shake.internal.n9
    public Object a(String str, String str2, String str3, Continuation continuation) {
        C4061e c4061e = dl.W.f42970a;
        Object C9 = dl.J.C(ExecutorC4060d.f50774b, new C0134f(this, str3, str2, str, null, 21), continuation);
        return C9 == Bj.h.getCOROUTINE_SUSPENDED() ? C9 : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(String str, DbChatMessage dbChatMessage, Continuation continuation) {
        C4061e c4061e = dl.W.f42970a;
        Object C9 = dl.J.C(ExecutorC4060d.f50774b, new C0127b0(dbChatMessage, this, str, (Continuation) null, 20), continuation);
        return C9 == Bj.h.getCOROUTINE_SUSPENDED() ? C9 : Unit.INSTANCE;
    }

    @Override // com.shakebugs.shake.internal.n9
    public Object b(Continuation continuation) {
        this.f40908a.n();
        return Unit.INSTANCE;
    }

    @Override // com.shakebugs.shake.internal.n9
    public Object a(String str, String str2, Continuation continuation) {
        C4061e c4061e = dl.W.f42970a;
        Object C9 = dl.J.C(ExecutorC4060d.f50774b, new O1(this, str2, str, null, 1), continuation);
        return C9 == Bj.h.getCOROUTINE_SUSPENDED() ? C9 : Unit.INSTANCE;
    }

    @Override // com.shakebugs.shake.internal.n9
    public Object a(Continuation continuation) {
        C4061e c4061e = dl.W.f42970a;
        return dl.J.C(ExecutorC4060d.f50774b, new S7.f(this, null, 9), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(String str, DbTicket dbTicket, Continuation continuation) {
        C4061e c4061e = dl.W.f42970a;
        Object C9 = dl.J.C(ExecutorC4060d.f50774b, new C0134f(dbTicket, this, str, (Continuation) null, 22), continuation);
        return C9 == Bj.h.getCOROUTINE_SUSPENDED() ? C9 : Unit.INSTANCE;
    }

    @Override // com.shakebugs.shake.internal.n9
    public Object a(String str, Continuation continuation) {
        DbTicket e10 = this.f40908a.e(str);
        if (e10 != null) {
            return this.f40910c.a(e10);
        }
        return null;
    }

    @Override // com.shakebugs.shake.internal.n9
    public InterfaceC3447i a(String ticketId) {
        Intrinsics.d(ticketId, "ticketId");
        InterfaceC3447i a2 = this.f40908a.a(ticketId);
        Intrinsics.c(a2, "db.observeTicket(ticketId)");
        f fVar = new f(a2, this);
        C4061e c4061e = dl.W.f42970a;
        return gl.a0.p(fVar, ExecutorC4060d.f50774b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(DbChatMessage dbChatMessage) {
        try {
            String lastActivity = this.f40908a.e(dbChatMessage.getTicketId()).getLastActivity();
            String str = "";
            if (lastActivity == null) {
                lastActivity = "";
            }
            long c2 = C2762l1.c(lastActivity);
            String timestamp = dbChatMessage.getTimestamp();
            if (timestamp != null) {
                str = timestamp;
            }
            long c4 = C2762l1.c(str);
            if (c2 == 0 || c4 == 0 || c2 <= c4) {
                return;
            }
            dbChatMessage.setTimestamp(C2762l1.a(c2 + 1, null, 2, null));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List a(FetchTicketsResponse fetchTicketsResponse) {
        int collectionSizeOrDefault;
        Object obj;
        List<ApiTicket> tickets = fetchTicketsResponse.getTickets();
        if (tickets != null) {
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(tickets, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            for (ApiTicket apiTicket : tickets) {
                String id2 = apiTicket.getId();
                String str = id2 == null ? "" : id2;
                String title = apiTicket.getTitle();
                String str2 = title == null ? "" : title;
                List<ApiChatMessage> messages = apiTicket.getMessages();
                ChatNotification chatNotification = null;
                if (messages != null) {
                    Iterator<T> it = messages.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (!((ApiChatMessage) obj).isRead()) {
                            break;
                        }
                    }
                    ApiChatMessage apiChatMessage = (ApiChatMessage) obj;
                    if (apiChatMessage != null) {
                        String message = apiChatMessage.getMessage();
                        chatNotification = new ChatNotification(str, str2, message == null ? "" : message, null, 8, null);
                    }
                }
                arrayList.add(chatNotification);
            }
            return CollectionsKt.H(arrayList);
        }
        return CollectionsKt.emptyList();
    }
}
