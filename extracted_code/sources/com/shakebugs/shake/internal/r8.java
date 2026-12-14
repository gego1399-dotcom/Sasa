package com.shakebugs.shake.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Looper;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.flutter.map.constants.Param;
import com.shakebugs.shake.chat.ChatNotification;
import com.shakebugs.shake.internal.data.db.models.DbChatMessage;
import com.shakebugs.shake.internal.data.db.models.DbChatParticipant;
import com.shakebugs.shake.internal.data.db.models.DbTicket;
import com.shakebugs.shake.internal.data.db.models.DbUser;
import com.shakebugs.shake.internal.domain.models.ActivityEvent;
import com.shakebugs.shake.internal.domain.models.ConsoleLogEvent;
import com.shakebugs.shake.internal.domain.models.LogEvent;
import com.shakebugs.shake.internal.domain.models.NetworkRequest;
import com.shakebugs.shake.internal.domain.models.NotificationEventResource;
import com.shakebugs.shake.internal.domain.models.SystemEvent;
import com.shakebugs.shake.internal.domain.models.TouchEvent;
import com.shakebugs.shake.internal.utils.DBUtils;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import io.sentry.protocol.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class r8 extends SQLiteOpenHelper implements InterfaceC2758k1 {

    /* renamed from: c, reason: collision with root package name */
    public static final a f41030c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final C2770n1 f41031a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.gson.i f41032b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements InterfaceC3447i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3447i f41033a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ r8 f41034b;

        public static final class a implements InterfaceC3448j {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3448j f41035a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ r8 f41036b;

            /* renamed from: com.shakebugs.shake.internal.r8$b$a$a, reason: collision with other inner class name */
            public static final class C0023a extends Cj.c {

                /* renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f41037a;

                /* renamed from: b, reason: collision with root package name */
                int f41038b;

                public C0023a(Continuation continuation) {
                    super(continuation);
                }

                @Override // Cj.a
                public final Object invokeSuspend(Object obj) {
                    this.f41037a = obj;
                    this.f41038b |= LinearLayoutManager.INVALID_OFFSET;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC3448j interfaceC3448j, r8 r8Var) {
                this.f41035a = interfaceC3448j;
                this.f41036b = r8Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // gl.InterfaceC3448j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof com.shakebugs.shake.internal.r8.b.a.C0023a
                    if (r0 == 0) goto L13
                    r0 = r6
                    com.shakebugs.shake.internal.r8$b$a$a r0 = (com.shakebugs.shake.internal.r8.b.a.C0023a) r0
                    int r1 = r0.f41038b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f41038b = r1
                    goto L18
                L13:
                    com.shakebugs.shake.internal.r8$b$a$a r0 = new com.shakebugs.shake.internal.r8$b$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f41037a
                    java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
                    int r2 = r0.f41038b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.a(r6)
                    goto L4a
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    kotlin.ResultKt.a(r6)
                    gl.j r6 = r4.f41035a
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    r5.getClass()
                    com.shakebugs.shake.internal.r8 r5 = r4.f41036b
                    java.util.List r5 = r5.u()
                    r0.f41038b = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L4a
                    return r1
                L4a:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.r8.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public b(InterfaceC3447i interfaceC3447i, r8 r8Var) {
            this.f41033a = interfaceC3447i;
            this.f41034b = r8Var;
        }

        @Override // gl.InterfaceC3447i
        public Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
            Object collect = this.f41033a.collect(new a(interfaceC3448j, this.f41034b), continuation);
            return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
        }
    }

    public static final class c implements InterfaceC3447i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3447i f41040a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ r8 f41041b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f41042c;

        public static final class a implements InterfaceC3448j {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3448j f41043a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ r8 f41044b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f41045c;

            /* renamed from: com.shakebugs.shake.internal.r8$c$a$a, reason: collision with other inner class name */
            public static final class C0024a extends Cj.c {

                /* renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f41046a;

                /* renamed from: b, reason: collision with root package name */
                int f41047b;

                public C0024a(Continuation continuation) {
                    super(continuation);
                }

                @Override // Cj.a
                public final Object invokeSuspend(Object obj) {
                    this.f41046a = obj;
                    this.f41047b |= LinearLayoutManager.INVALID_OFFSET;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC3448j interfaceC3448j, r8 r8Var, String str) {
                this.f41043a = interfaceC3448j;
                this.f41044b = r8Var;
                this.f41045c = str;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // gl.InterfaceC3448j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof com.shakebugs.shake.internal.r8.c.a.C0024a
                    if (r0 == 0) goto L13
                    r0 = r6
                    com.shakebugs.shake.internal.r8$c$a$a r0 = (com.shakebugs.shake.internal.r8.c.a.C0024a) r0
                    int r1 = r0.f41047b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f41047b = r1
                    goto L18
                L13:
                    com.shakebugs.shake.internal.r8$c$a$a r0 = new com.shakebugs.shake.internal.r8$c$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f41046a
                    java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
                    int r2 = r0.f41047b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.a(r6)
                    goto L4c
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    kotlin.ResultKt.a(r6)
                    gl.j r6 = r4.f41043a
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    r5.getClass()
                    com.shakebugs.shake.internal.r8 r5 = r4.f41044b
                    java.lang.String r2 = r4.f41045c
                    java.util.List r5 = r5.d(r2)
                    r0.f41047b = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L4c
                    return r1
                L4c:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.r8.c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public c(InterfaceC3447i interfaceC3447i, r8 r8Var, String str) {
            this.f41040a = interfaceC3447i;
            this.f41041b = r8Var;
            this.f41042c = str;
        }

        @Override // gl.InterfaceC3447i
        public Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
            Object collect = this.f41040a.collect(new a(interfaceC3448j, this.f41041b, this.f41042c), continuation);
            return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
        }
    }

    public static final class d implements InterfaceC3447i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3447i f41049a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ r8 f41050b;

        public static final class a implements InterfaceC3448j {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3448j f41051a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ r8 f41052b;

            /* renamed from: com.shakebugs.shake.internal.r8$d$a$a, reason: collision with other inner class name */
            public static final class C0025a extends Cj.c {

                /* renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f41053a;

                /* renamed from: b, reason: collision with root package name */
                int f41054b;

                public C0025a(Continuation continuation) {
                    super(continuation);
                }

                @Override // Cj.a
                public final Object invokeSuspend(Object obj) {
                    this.f41053a = obj;
                    this.f41054b |= LinearLayoutManager.INVALID_OFFSET;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC3448j interfaceC3448j, r8 r8Var) {
                this.f41051a = interfaceC3448j;
                this.f41052b = r8Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // gl.InterfaceC3448j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof com.shakebugs.shake.internal.r8.d.a.C0025a
                    if (r0 == 0) goto L13
                    r0 = r6
                    com.shakebugs.shake.internal.r8$d$a$a r0 = (com.shakebugs.shake.internal.r8.d.a.C0025a) r0
                    int r1 = r0.f41054b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f41054b = r1
                    goto L18
                L13:
                    com.shakebugs.shake.internal.r8$d$a$a r0 = new com.shakebugs.shake.internal.r8$d$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f41053a
                    java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
                    int r2 = r0.f41054b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.a(r6)
                    goto L4a
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    kotlin.ResultKt.a(r6)
                    gl.j r6 = r4.f41051a
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    r5.getClass()
                    com.shakebugs.shake.internal.r8 r5 = r4.f41052b
                    java.util.List r5 = r5.i()
                    r0.f41054b = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L4a
                    return r1
                L4a:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.r8.d.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public d(InterfaceC3447i interfaceC3447i, r8 r8Var) {
            this.f41049a = interfaceC3447i;
            this.f41050b = r8Var;
        }

        @Override // gl.InterfaceC3447i
        public Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
            Object collect = this.f41049a.collect(new a(interfaceC3448j, this.f41050b), continuation);
            return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
        }
    }

    public static final class e implements InterfaceC3447i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3447i f41056a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ r8 f41057b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f41058c;

        public static final class a implements InterfaceC3448j {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3448j f41059a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ r8 f41060b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f41061c;

            /* renamed from: com.shakebugs.shake.internal.r8$e$a$a, reason: collision with other inner class name */
            public static final class C0026a extends Cj.c {

                /* renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f41062a;

                /* renamed from: b, reason: collision with root package name */
                int f41063b;

                public C0026a(Continuation continuation) {
                    super(continuation);
                }

                @Override // Cj.a
                public final Object invokeSuspend(Object obj) {
                    this.f41062a = obj;
                    this.f41063b |= LinearLayoutManager.INVALID_OFFSET;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC3448j interfaceC3448j, r8 r8Var, String str) {
                this.f41059a = interfaceC3448j;
                this.f41060b = r8Var;
                this.f41061c = str;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // gl.InterfaceC3448j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof com.shakebugs.shake.internal.r8.e.a.C0026a
                    if (r0 == 0) goto L13
                    r0 = r6
                    com.shakebugs.shake.internal.r8$e$a$a r0 = (com.shakebugs.shake.internal.r8.e.a.C0026a) r0
                    int r1 = r0.f41063b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f41063b = r1
                    goto L18
                L13:
                    com.shakebugs.shake.internal.r8$e$a$a r0 = new com.shakebugs.shake.internal.r8$e$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f41062a
                    java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
                    int r2 = r0.f41063b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.a(r6)
                    goto L4c
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    kotlin.ResultKt.a(r6)
                    gl.j r6 = r4.f41059a
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    r5.getClass()
                    com.shakebugs.shake.internal.r8 r5 = r4.f41060b
                    java.lang.String r2 = r4.f41061c
                    com.shakebugs.shake.internal.data.db.models.DbTicket r5 = r5.e(r2)
                    r0.f41063b = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L4c
                    return r1
                L4c:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.r8.e.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public e(InterfaceC3447i interfaceC3447i, r8 r8Var, String str) {
            this.f41056a = interfaceC3447i;
            this.f41057b = r8Var;
            this.f41058c = str;
        }

        @Override // gl.InterfaceC3447i
        public Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
            Object collect = this.f41056a.collect(new a(interfaceC3448j, this.f41057b, this.f41058c), continuation);
            return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
        }
    }

    public static final class f implements InterfaceC3447i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3447i f41065a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ r8 f41066b;

        public static final class a implements InterfaceC3448j {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3448j f41067a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ r8 f41068b;

            /* renamed from: com.shakebugs.shake.internal.r8$f$a$a, reason: collision with other inner class name */
            public static final class C0027a extends Cj.c {

                /* renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f41069a;

                /* renamed from: b, reason: collision with root package name */
                int f41070b;

                public C0027a(Continuation continuation) {
                    super(continuation);
                }

                @Override // Cj.a
                public final Object invokeSuspend(Object obj) {
                    this.f41069a = obj;
                    this.f41070b |= LinearLayoutManager.INVALID_OFFSET;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC3448j interfaceC3448j, r8 r8Var) {
                this.f41067a = interfaceC3448j;
                this.f41068b = r8Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // gl.InterfaceC3448j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof com.shakebugs.shake.internal.r8.f.a.C0027a
                    if (r0 == 0) goto L13
                    r0 = r6
                    com.shakebugs.shake.internal.r8$f$a$a r0 = (com.shakebugs.shake.internal.r8.f.a.C0027a) r0
                    int r1 = r0.f41070b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f41070b = r1
                    goto L18
                L13:
                    com.shakebugs.shake.internal.r8$f$a$a r0 = new com.shakebugs.shake.internal.r8$f$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f41069a
                    java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
                    int r2 = r0.f41070b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.a(r6)
                    goto L4a
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    kotlin.ResultKt.a(r6)
                    gl.j r6 = r4.f41067a
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    r5.getClass()
                    com.shakebugs.shake.internal.r8 r5 = r4.f41068b
                    java.util.List r5 = r5.h()
                    r0.f41070b = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L4a
                    return r1
                L4a:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.r8.f.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public f(InterfaceC3447i interfaceC3447i, r8 r8Var) {
            this.f41065a = interfaceC3447i;
            this.f41066b = r8Var;
        }

        @Override // gl.InterfaceC3447i
        public Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
            Object collect = this.f41065a.collect(new a(interfaceC3448j, this.f41066b), continuation);
            return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
        }
    }

    public static final class g implements InterfaceC3447i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3447i f41072a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ r8 f41073b;

        public static final class a implements InterfaceC3448j {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3448j f41074a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ r8 f41075b;

            /* renamed from: com.shakebugs.shake.internal.r8$g$a$a, reason: collision with other inner class name */
            public static final class C0028a extends Cj.c {

                /* renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f41076a;

                /* renamed from: b, reason: collision with root package name */
                int f41077b;

                public C0028a(Continuation continuation) {
                    super(continuation);
                }

                @Override // Cj.a
                public final Object invokeSuspend(Object obj) {
                    this.f41076a = obj;
                    this.f41077b |= LinearLayoutManager.INVALID_OFFSET;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC3448j interfaceC3448j, r8 r8Var) {
                this.f41074a = interfaceC3448j;
                this.f41075b = r8Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // gl.InterfaceC3448j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof com.shakebugs.shake.internal.r8.g.a.C0028a
                    if (r0 == 0) goto L13
                    r0 = r6
                    com.shakebugs.shake.internal.r8$g$a$a r0 = (com.shakebugs.shake.internal.r8.g.a.C0028a) r0
                    int r1 = r0.f41077b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f41077b = r1
                    goto L18
                L13:
                    com.shakebugs.shake.internal.r8$g$a$a r0 = new com.shakebugs.shake.internal.r8$g$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f41076a
                    java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
                    int r2 = r0.f41077b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.a(r6)
                    goto L4a
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    kotlin.ResultKt.a(r6)
                    gl.j r6 = r4.f41074a
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    r5.getClass()
                    com.shakebugs.shake.internal.r8 r5 = r4.f41075b
                    com.shakebugs.shake.internal.data.db.models.DbUser r5 = r5.f()
                    r0.f41077b = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L4a
                    return r1
                L4a:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.r8.g.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public g(InterfaceC3447i interfaceC3447i, r8 r8Var) {
            this.f41072a = interfaceC3447i;
            this.f41073b = r8Var;
        }

        @Override // gl.InterfaceC3447i
        public Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
            Object collect = this.f41072a.collect(new a(interfaceC3448j, this.f41073b), continuation);
            return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r8(Context context, C2770n1 dbObservables) {
        super(context, "shake", (SQLiteDatabase.CursorFactory) null, 13);
        Intrinsics.d(dbObservables, "dbObservables");
        this.f41031a = dbObservables;
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.f33333g = true;
        this.f41032b = jVar.a();
    }

    private final void a(SQLiteDatabase sQLiteDatabase, int i10) {
        if (i10 < 10) {
            j(sQLiteDatabase);
            l(sQLiteDatabase);
        }
    }

    private final void b(SQLiteDatabase sQLiteDatabase, int i10) {
        if (i10 < 11) {
            b(sQLiteDatabase);
            n(sQLiteDatabase);
        }
    }

    private final void c(SQLiteDatabase sQLiteDatabase, int i10) {
        if (i10 < 12) {
            sQLiteDatabase.execSQL("DROP TABLE tickets");
            c(sQLiteDatabase);
            d(sQLiteDatabase);
            j(sQLiteDatabase);
        }
    }

    private final void d(SQLiteDatabase sQLiteDatabase, int i10) {
        if (i10 < 13) {
            sQLiteDatabase.execSQL("ALTER TABLE chat_messages ADD COLUMN read INTEGER DEFAULT 1");
        }
    }

    private final void e(SQLiteDatabase sQLiteDatabase, int i10) {
        if (i10 < 2) {
            g(sQLiteDatabase);
        }
    }

    private final void f(SQLiteDatabase sQLiteDatabase, int i10) {
        if (i10 < 3) {
            a(sQLiteDatabase);
        }
    }

    private final void g(SQLiteDatabase sQLiteDatabase, int i10) {
        if (i10 < 4) {
            o(sQLiteDatabase);
        }
    }

    private final void h(SQLiteDatabase sQLiteDatabase, int i10) {
        if (i10 < 5) {
            i(sQLiteDatabase);
        }
    }

    private final void i(SQLiteDatabase sQLiteDatabase, int i10) {
        if (i10 < 6) {
            f(sQLiteDatabase);
        }
    }

    private final void j(SQLiteDatabase sQLiteDatabase, int i10) {
        if (i10 < 7) {
            h(sQLiteDatabase);
        }
    }

    private final void k(SQLiteDatabase sQLiteDatabase, int i10) {
        if (i10 < 8) {
            o(sQLiteDatabase);
        }
    }

    private final void l(SQLiteDatabase sQLiteDatabase, int i10) {
        if (i10 < 9) {
            e(sQLiteDatabase);
        }
    }

    private final void n(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("DROP TABLE tickets");
        sQLiteDatabase.execSQL("CREATE TABLE tickets (id TEXT PRIMARY KEY, screenshot TEXT, time TEXT, title TEXT, type TEXT)");
    }

    private final void o(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("DROP TABLE touch_events");
        sQLiteDatabase.execSQL("CREATE TABLE touch_events (id INTEGER PRIMARY KEY,class_name TEXT,property TEXT,property_type TEXT,touch_type TEXT,timestamp TEXT)");
    }

    private final void v() {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            d4.a("Calling database on main thread!");
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public List m() {
        v();
        ArrayList arrayList = new ArrayList();
        try {
            Cursor query = getReadableDatabase().query("notification_events", null, null, null, null, null, null);
            while (query != null) {
                try {
                    if (!query.moveToNext()) {
                        break;
                    }
                    int columnIndex = query.getColumnIndex("title");
                    int columnIndex2 = query.getColumnIndex("description");
                    int columnIndex3 = query.getColumnIndex("timestamp");
                    String string = query.getString(columnIndex);
                    String string2 = query.getString(columnIndex2);
                    String string3 = query.getString(columnIndex3);
                    NotificationEventResource notificationEventResource = new NotificationEventResource();
                    notificationEventResource.setTitle(string);
                    notificationEventResource.setDescription(string2);
                    notificationEventResource.setTimestamp(string3);
                    arrayList.add(notificationEventResource);
                } finally {
                }
            }
            Unit unit = Unit.INSTANCE;
            P4.y.A(query, null);
            return arrayList;
        } catch (Exception e10) {
            d4.a("Failed to get notification events.", e10);
            return arrayList;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db2) {
        Intrinsics.d(db2, "db");
        try {
            k(db2);
            g(db2);
            a(db2);
            o(db2);
            i(db2);
            f(db2);
            h(db2);
            e(db2);
            j(db2);
            l(db2);
            b(db2);
            c(db2);
            d(db2);
        } catch (Exception e10) {
            d4.a("Failed to create database.", e10);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db2, int i10, int i11) {
        Intrinsics.d(db2, "db");
        try {
            e(db2, i10);
            f(db2, i10);
            g(db2, i10);
            h(db2, i10);
            i(db2, i10);
            j(db2, i10);
            k(db2, i10);
            l(db2, i10);
            a(db2, i10);
            b(db2, i10);
            c(db2, i10);
            d(db2, i10);
        } catch (Exception e10) {
            d4.a("Failed to upgrade database.", e10);
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void p() {
        try {
            getWritableDatabase().delete("users", null, null);
            AbstractC2766m1.a(this.f41031a.d());
        } catch (Exception e10) {
            d4.a("Failed to delete user.", e10);
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public List q() {
        v();
        ArrayList arrayList = new ArrayList();
        try {
            Cursor query = getReadableDatabase().query("log_events", null, null, null, null, null, null);
            while (query != null) {
                try {
                    if (!query.moveToNext()) {
                        break;
                    }
                    int columnIndex = query.getColumnIndex("message");
                    int columnIndex2 = query.getColumnIndex("level");
                    int columnIndex3 = query.getColumnIndex("timestamp");
                    String string = query.getString(columnIndex);
                    String string2 = query.getString(columnIndex2);
                    String string3 = query.getString(columnIndex3);
                    LogEvent logEvent = new LogEvent();
                    logEvent.setMessage(string);
                    logEvent.setLevel(string2);
                    logEvent.setTimestamp(string3);
                    arrayList.add(logEvent);
                } finally {
                }
            }
            Unit unit = Unit.INSTANCE;
            P4.y.A(query, null);
            return arrayList;
        } catch (Exception e10) {
            d4.a("Failed to get log events.", e10);
            return arrayList;
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public List r() {
        v();
        ArrayList arrayList = new ArrayList();
        try {
            Cursor query = getReadableDatabase().query("touch_events", null, null, null, null, null, null);
            while (query != null) {
                try {
                    if (!query.moveToNext()) {
                        break;
                    }
                    int columnIndex = query.getColumnIndex("class_name");
                    int columnIndex2 = query.getColumnIndex("property");
                    int columnIndex3 = query.getColumnIndex("property_type");
                    int columnIndex4 = query.getColumnIndex("touch_type");
                    int columnIndex5 = query.getColumnIndex("timestamp");
                    String string = query.getString(columnIndex);
                    String string2 = query.getString(columnIndex2);
                    String string3 = query.getString(columnIndex3);
                    Intrinsics.c(string3, "c.getString(propertyTypeIndex)");
                    TouchEvent.PropertyType valueOf = TouchEvent.PropertyType.valueOf(string3);
                    String string4 = query.getString(columnIndex4);
                    String string5 = query.getString(columnIndex5);
                    TouchEvent touchEvent = new TouchEvent();
                    touchEvent.setClassName(string);
                    touchEvent.setProperty(string2);
                    touchEvent.setPropertyType(valueOf);
                    touchEvent.setTouchType(string4);
                    touchEvent.setTimestamp(string5);
                    arrayList.add(touchEvent);
                } finally {
                }
            }
            Unit unit = Unit.INSTANCE;
            P4.y.A(query, null);
            return arrayList;
        } catch (Exception e10) {
            d4.a("Failed to get touch events.", e10);
            return arrayList;
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public List s() {
        v();
        ArrayList arrayList = new ArrayList();
        try {
            Cursor query = getReadableDatabase().query("network_requests", null, null, null, null, null, null);
            while (query != null) {
                try {
                    if (!query.moveToNext()) {
                        break;
                    }
                    int columnIndex = query.getColumnIndex("method");
                    int columnIndex2 = query.getColumnIndex("status_code");
                    int columnIndex3 = query.getColumnIndex("url");
                    int columnIndex4 = query.getColumnIndex("request_body");
                    int columnIndex5 = query.getColumnIndex("request_headers");
                    int columnIndex6 = query.getColumnIndex("response_body");
                    int columnIndex7 = query.getColumnIndex("response_headers");
                    int columnIndex8 = query.getColumnIndex("timestamp");
                    int columnIndex9 = query.getColumnIndex(Param.DURATION);
                    String string = query.getString(columnIndex);
                    String string2 = query.getString(columnIndex2);
                    String string3 = query.getString(columnIndex3);
                    String string4 = query.getString(columnIndex4);
                    String string5 = query.getString(columnIndex5);
                    String string6 = query.getString(columnIndex6);
                    String string7 = query.getString(columnIndex7);
                    String string8 = query.getString(columnIndex8);
                    float f6 = query.getFloat(columnIndex9);
                    Map<String, String> a2 = DBUtils.a(this.f41032b, string5);
                    Map<String, String> a10 = DBUtils.a(this.f41032b, string7);
                    NetworkRequest networkRequest = new NetworkRequest();
                    networkRequest.setMethod(string);
                    networkRequest.setStatusCode(string2);
                    networkRequest.setUrl(string3);
                    networkRequest.setRequestBody(string4);
                    networkRequest.setResponseBody(string6);
                    networkRequest.setTimestamp(string8);
                    networkRequest.setDuration(f6);
                    networkRequest.setRequestHeaders(a2);
                    networkRequest.setResponseHeaders(a10);
                    arrayList.add(networkRequest);
                } finally {
                }
            }
            Unit unit = Unit.INSTANCE;
            P4.y.A(query, null);
            return arrayList;
        } catch (Exception e10) {
            d4.a("Failed to get network requests.", e10);
            return arrayList;
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void t() {
        try {
            getWritableDatabase().delete("chat_messages", null, null);
            AbstractC2766m1.a(this.f41031a.a());
        } catch (Exception e10) {
            d4.a("Failed to clear chat messages.", e10);
        }
    }

    public List u() {
        v();
        ArrayList arrayList = new ArrayList();
        try {
            Cursor query = getReadableDatabase().query("chat_messages", null, null, null, null, null, "timestamp ASC");
            while (query != null) {
                try {
                    if (!query.moveToNext()) {
                        break;
                    }
                    int columnIndex = query.getColumnIndex(User.JsonKeys.ID);
                    int columnIndex2 = query.getColumnIndex("body");
                    int columnIndex3 = query.getColumnIndex("synced");
                    int columnIndex4 = query.getColumnIndex("failed");
                    int columnIndex5 = query.getColumnIndex("read");
                    int columnIndex6 = query.getColumnIndex(ChatNotification.ID);
                    int columnIndex7 = query.getColumnIndex("timestamp");
                    int columnIndex8 = query.getColumnIndex("sender_id");
                    String string = query.getString(columnIndex);
                    String string2 = query.getString(columnIndex2);
                    int i10 = query.getInt(columnIndex3);
                    int i11 = query.getInt(columnIndex4);
                    int i12 = query.getInt(columnIndex5);
                    String string3 = query.getString(columnIndex6);
                    String string4 = query.getString(columnIndex7);
                    String string5 = query.getString(columnIndex8);
                    DbChatMessage dbChatMessage = new DbChatMessage(null, null, 0, 0, 0, null, null, null, 255, null);
                    dbChatMessage.setId(string);
                    dbChatMessage.setBody(string2);
                    dbChatMessage.setSynced(i10);
                    dbChatMessage.setFailed(i11);
                    dbChatMessage.setRead(i12);
                    dbChatMessage.setTicketId(string3);
                    dbChatMessage.setTimestamp(string4);
                    dbChatMessage.setSenderId(string5);
                    arrayList.add(dbChatMessage);
                } finally {
                }
            }
            Unit unit = Unit.INSTANCE;
            P4.y.A(query, null);
            return arrayList;
        } catch (Exception e10) {
            d4.a("Failed to get chat messages.", e10);
            return arrayList;
        }
    }

    private final void d(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE chat_participants (id TEXT PRIMARY KEY, name TEXT, role TEXT)");
    }

    private final void e(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE console_log_events (id INTEGER PRIMARY KEY, message TEXT, timestamp TEXT)");
    }

    private final void f(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE log_events (id INTEGER PRIMARY KEY, message TEXT, level TEXT, timestamp TEXT)");
    }

    private final void g(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE network_requests (id INTEGER PRIMARY KEY, method TEXT, status_code TEXT, url TEXT, request_body TEXT, request_headers TEXT,response_body TEXT, response_headers TEXT,timestamp TEXT, duration FLOAT)");
    }

    private final void h(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE notification_events (id INTEGER PRIMARY KEY, title TEXT, description TEXT, timestamp TEXT)");
    }

    private final void i(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE system_events (id INTEGER PRIMARY KEY, state TEXT, timestamp TEXT)");
    }

    private final void j(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE tickets (id TEXT PRIMARY KEY, screenshot TEXT, time TEXT, title TEXT, type TEXT, last_activity TEXT, synced_read INTEGER)");
    }

    private final void k(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE touch_events (id INTEGER PRIMARY KEY, class_name TEXT, property TEXT, `view` TEXT, timestamp TEXT)");
    }

    private final void l(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE users (id INTEGER PRIMARY KEY, synced INTEGER, user_id TEXT, end_user_id TEXT, metadata TEXT)");
    }

    private final void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE view_controller_history_events (id INTEGER PRIMARY KEY, view_controller TEXT, method TEXT, timestamp TEXT)");
    }

    private final void b(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE branding (id TEXT PRIMARY KEY, color TEXT, slogan TEXT)");
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void d(List consoleLogEvents) {
        SQLiteDatabase sQLiteDatabase;
        Intrinsics.d(consoleLogEvents, "consoleLogEvents");
        v();
        SQLiteDatabase sQLiteDatabase2 = null;
        try {
            try {
                sQLiteDatabase = getWritableDatabase();
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            sQLiteDatabase.beginTransaction();
            Iterator it = consoleLogEvents.iterator();
            while (it.hasNext()) {
                ConsoleLogEvent consoleLogEvent = (ConsoleLogEvent) it.next();
                ContentValues contentValues = new ContentValues();
                contentValues.put("message", consoleLogEvent.getMessage());
                contentValues.put("timestamp", consoleLogEvent.getTimestamp());
                sQLiteDatabase.insert("console_log_events", null, contentValues);
            }
            sQLiteDatabase.setTransactionSuccessful();
        } catch (Exception e11) {
            e = e11;
            sQLiteDatabase2 = sQLiteDatabase;
            d4.a("Failed to insert console log events.", e);
            sQLiteDatabase = sQLiteDatabase2;
            m(sQLiteDatabase);
            g("console_log_events");
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase2 = sQLiteDatabase;
            m(sQLiteDatabase2);
            throw th;
        }
        m(sQLiteDatabase);
        g("console_log_events");
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public List e() {
        v();
        ArrayList arrayList = new ArrayList();
        try {
            Cursor query = getReadableDatabase().query("console_log_events", null, null, null, null, null, null);
            while (query != null) {
                try {
                    if (!query.moveToNext()) {
                        break;
                    }
                    int columnIndex = query.getColumnIndex("message");
                    int columnIndex2 = query.getColumnIndex("timestamp");
                    String string = query.getString(columnIndex);
                    String string2 = query.getString(columnIndex2);
                    ConsoleLogEvent consoleLogEvent = new ConsoleLogEvent();
                    consoleLogEvent.setMessage(string);
                    consoleLogEvent.setTimestamp(string2);
                    arrayList.add(consoleLogEvent);
                } finally {
                }
            }
            Unit unit = Unit.INSTANCE;
            P4.y.A(query, null);
            return arrayList;
        } catch (Exception e10) {
            d4.a("Failed to get console log events.", e10);
            return arrayList;
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void f(String ticketId) {
        Intrinsics.d(ticketId, "ticketId");
        v();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("read", (Integer) 1);
            getWritableDatabase().update("chat_messages", contentValues, "ticket_id = ?", new String[]{ticketId});
            AbstractC2766m1.a(this.f41031a.a());
        } catch (Exception e10) {
            d4.a("Failed to update chat message read.", e10);
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public List g() {
        v();
        ArrayList arrayList = new ArrayList();
        try {
            Cursor query = getReadableDatabase().query("view_controller_history_events", null, null, null, null, null, null);
            while (query != null) {
                try {
                    if (!query.moveToNext()) {
                        break;
                    }
                    int columnIndex = query.getColumnIndex("view_controller");
                    int columnIndex2 = query.getColumnIndex("method");
                    int columnIndex3 = query.getColumnIndex("timestamp");
                    String string = query.getString(columnIndex);
                    String string2 = query.getString(columnIndex2);
                    String string3 = query.getString(columnIndex3);
                    ActivityEvent activityEvent = new ActivityEvent();
                    activityEvent.setActivity(string);
                    activityEvent.setMethod(string2);
                    activityEvent.setTimestamp(string3);
                    arrayList.add(activityEvent);
                } finally {
                }
            }
            Unit unit = Unit.INSTANCE;
            P4.y.A(query, null);
            return arrayList;
        } catch (Exception e10) {
            d4.a("Failed to get activity events history.", e10);
            return arrayList;
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public List h() {
        v();
        ArrayList arrayList = new ArrayList();
        try {
            Cursor query = getReadableDatabase().query("tickets", null, null, null, null, null, "last_activity DESC");
            while (query != null) {
                try {
                    if (!query.moveToNext()) {
                        break;
                    }
                    int columnIndex = query.getColumnIndex(User.JsonKeys.ID);
                    int columnIndex2 = query.getColumnIndex("screenshot");
                    int columnIndex3 = query.getColumnIndex("time");
                    int columnIndex4 = query.getColumnIndex("title");
                    int columnIndex5 = query.getColumnIndex("type");
                    int columnIndex6 = query.getColumnIndex("last_activity");
                    int columnIndex7 = query.getColumnIndex("synced_read");
                    String string = query.getString(columnIndex);
                    String string2 = query.getString(columnIndex2);
                    String string3 = query.getString(columnIndex3);
                    String string4 = query.getString(columnIndex4);
                    String string5 = query.getString(columnIndex5);
                    String string6 = query.getString(columnIndex6);
                    int i10 = query.getInt(columnIndex7);
                    DbTicket dbTicket = new DbTicket(null, null, null, null, null, null, 0, 127, null);
                    dbTicket.setId(string);
                    dbTicket.setScreenshot(string2);
                    dbTicket.setTime(string3);
                    dbTicket.setTitle(string4);
                    dbTicket.setType(string5);
                    dbTicket.setLastActivity(string6);
                    dbTicket.setSyncedRead(i10);
                    arrayList.add(dbTicket);
                } finally {
                }
            }
            Unit unit = Unit.INSTANCE;
            P4.y.A(query, null);
            return arrayList;
        } catch (Exception e10) {
            d4.a("Failed to get tickets.", e10);
            return arrayList;
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public List i() {
        v();
        ArrayList arrayList = new ArrayList();
        try {
            Cursor query = getReadableDatabase().query("chat_participants", null, null, null, null, null, null);
            while (query != null) {
                try {
                    if (!query.moveToNext()) {
                        break;
                    }
                    int columnIndex = query.getColumnIndex(User.JsonKeys.ID);
                    int columnIndex2 = query.getColumnIndex("name");
                    int columnIndex3 = query.getColumnIndex("role");
                    String string = query.getString(columnIndex);
                    String string2 = query.getString(columnIndex2);
                    String string3 = query.getString(columnIndex3);
                    DbChatParticipant dbChatParticipant = new DbChatParticipant(null, null, null, 7, null);
                    dbChatParticipant.setId(string);
                    dbChatParticipant.setName(string2);
                    dbChatParticipant.setRole(string3);
                    arrayList.add(dbChatParticipant);
                } finally {
                }
            }
            Unit unit = Unit.INSTANCE;
            P4.y.A(query, null);
            return arrayList;
        } catch (Exception e10) {
            d4.a("Failed to get chat participants.", e10);
            return arrayList;
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public List j() {
        v();
        ArrayList arrayList = new ArrayList();
        try {
            Cursor query = getReadableDatabase().query("system_events", null, null, null, null, null, null);
            while (query != null) {
                try {
                    if (!query.moveToNext()) {
                        break;
                    }
                    int columnIndex = query.getColumnIndex("state");
                    int columnIndex2 = query.getColumnIndex("timestamp");
                    String string = query.getString(columnIndex);
                    String string2 = query.getString(columnIndex2);
                    SystemEvent systemEvent = new SystemEvent();
                    systemEvent.setState(string);
                    systemEvent.setTimestamp(string2);
                    arrayList.add(systemEvent);
                } finally {
                }
            }
            Unit unit = Unit.INSTANCE;
            P4.y.A(query, null);
            return arrayList;
        } catch (Exception e10) {
            d4.a("Failed to get system events.", e10);
            return arrayList;
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void k() {
        v();
        try {
            getWritableDatabase().delete("console_log_events", null, null);
        } catch (Exception e10) {
            d4.a("Failed to clear console log events.", e10);
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public List l() {
        v();
        ArrayList arrayList = new ArrayList();
        try {
            Cursor query = getReadableDatabase().query("tickets", null, "synced_read = ?", new String[]{"0"}, null, null, "time DESC");
            while (query != null) {
                try {
                    if (!query.moveToNext()) {
                        break;
                    }
                    int columnIndex = query.getColumnIndex(User.JsonKeys.ID);
                    int columnIndex2 = query.getColumnIndex("screenshot");
                    int columnIndex3 = query.getColumnIndex("time");
                    int columnIndex4 = query.getColumnIndex("title");
                    int columnIndex5 = query.getColumnIndex("type");
                    int columnIndex6 = query.getColumnIndex("last_activity");
                    int columnIndex7 = query.getColumnIndex("synced_read");
                    String string = query.getString(columnIndex);
                    String string2 = query.getString(columnIndex2);
                    String string3 = query.getString(columnIndex3);
                    String string4 = query.getString(columnIndex4);
                    String string5 = query.getString(columnIndex5);
                    String string6 = query.getString(columnIndex6);
                    int i10 = query.getInt(columnIndex7);
                    DbTicket dbTicket = new DbTicket(null, null, null, null, null, null, 0, 127, null);
                    dbTicket.setId(string);
                    dbTicket.setScreenshot(string2);
                    dbTicket.setTime(string3);
                    dbTicket.setTitle(string4);
                    dbTicket.setType(string5);
                    dbTicket.setLastActivity(string6);
                    dbTicket.setSyncedRead(i10);
                    arrayList.add(dbTicket);
                } finally {
                }
            }
            Unit unit = Unit.INSTANCE;
            P4.y.A(query, null);
            return arrayList;
        } catch (Exception e10) {
            d4.a("Failed to get unsynced tickets.", e10);
            return arrayList;
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void n() {
        try {
            getWritableDatabase().delete("chat_participants", null, null);
            AbstractC2766m1.a(this.f41031a.b());
        } catch (Exception e10) {
            d4.a("Failed to clear chat participants.", e10);
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void o() {
        try {
            getWritableDatabase().delete("tickets", null, null);
            AbstractC2766m1.a(this.f41031a.c());
        } catch (Exception e10) {
            d4.a("Failed to clear tickets.", e10);
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void a(TouchEvent touchEvent) {
        Intrinsics.d(touchEvent, "touchEvent");
        v();
        if (t8.b(touchEvent.getTimestamp())) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("class_name", touchEvent.getClassName());
            contentValues.put("property", touchEvent.getProperty());
            contentValues.put("property_type", touchEvent.getPropertyType().name());
            contentValues.put("touch_type", touchEvent.getTouchType());
            contentValues.put("timestamp", touchEvent.getTimestamp());
            getWritableDatabase().insert("touch_events", null, contentValues);
            g("touch_events");
        } catch (Exception e10) {
            d4.a("Failed to insert a touch event.", e10);
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public InterfaceC3447i b() {
        return new d(this.f41031a.b(), this);
    }

    private final void c(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE chat_messages (id TEXT PRIMARY KEY, body TEXT, synced INTEGER, failed INTEGER, read INTEGER, ticket_id TEXT, timestamp TEXT, sender_id TEXT)");
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public InterfaceC3447i b(String ticketId) {
        Intrinsics.d(ticketId, "ticketId");
        return new c(this.f41031a.a(), this, ticketId);
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void c(List chatParticipants) {
        SQLiteDatabase sQLiteDatabase;
        Intrinsics.d(chatParticipants, "chatParticipants");
        if (chatParticipants.isEmpty()) {
            return;
        }
        v();
        SQLiteDatabase sQLiteDatabase2 = null;
        try {
            try {
                sQLiteDatabase = getWritableDatabase();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e10) {
            e = e10;
        }
        try {
            sQLiteDatabase.beginTransaction();
            Iterator it = chatParticipants.iterator();
            while (it.hasNext()) {
                DbChatParticipant dbChatParticipant = (DbChatParticipant) it.next();
                String id2 = dbChatParticipant.getId();
                String name = dbChatParticipant.getName();
                String role = dbChatParticipant.getRole();
                ContentValues contentValues = new ContentValues();
                contentValues.put(User.JsonKeys.ID, id2);
                contentValues.put("name", name);
                contentValues.put("role", role);
                sQLiteDatabase.insertWithOnConflict("chat_participants", null, contentValues, 5);
            }
            sQLiteDatabase.setTransactionSuccessful();
            AbstractC2766m1.a(this.f41031a.b());
        } catch (Exception e11) {
            e = e11;
            sQLiteDatabase2 = sQLiteDatabase;
            d4.a("Failed to insert chat participants.", e);
            sQLiteDatabase = sQLiteDatabase2;
            m(sQLiteDatabase);
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase2 = sQLiteDatabase;
            m(sQLiteDatabase2);
            throw th;
        }
        m(sQLiteDatabase);
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void b(List chatMessages) {
        SQLiteDatabase sQLiteDatabase;
        Intrinsics.d(chatMessages, "chatMessages");
        if (chatMessages.isEmpty()) {
            return;
        }
        v();
        SQLiteDatabase sQLiteDatabase2 = null;
        try {
            try {
                sQLiteDatabase = getWritableDatabase();
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            sQLiteDatabase.beginTransaction();
            Iterator it = chatMessages.iterator();
            while (it.hasNext()) {
                DbChatMessage dbChatMessage = (DbChatMessage) it.next();
                String id2 = dbChatMessage.getId();
                String body = dbChatMessage.getBody();
                int synced = dbChatMessage.getSynced();
                int failed = dbChatMessage.getFailed();
                int read = dbChatMessage.getRead();
                String ticketId = dbChatMessage.getTicketId();
                String timestamp = dbChatMessage.getTimestamp();
                String senderId = dbChatMessage.getSenderId();
                ContentValues contentValues = new ContentValues();
                contentValues.put(User.JsonKeys.ID, id2);
                contentValues.put("body", body);
                contentValues.put("synced", Integer.valueOf(synced));
                contentValues.put("failed", Integer.valueOf(failed));
                contentValues.put("read", Integer.valueOf(read));
                contentValues.put(ChatNotification.ID, ticketId);
                contentValues.put("timestamp", timestamp);
                contentValues.put("sender_id", senderId);
                sQLiteDatabase.insertWithOnConflict("chat_messages", null, contentValues, 5);
            }
            sQLiteDatabase.setTransactionSuccessful();
            AbstractC2766m1.a(this.f41031a.a());
        } catch (Exception e11) {
            e = e11;
            sQLiteDatabase2 = sQLiteDatabase;
            d4.a("Failed to insert chat messages.", e);
            sQLiteDatabase = sQLiteDatabase2;
            m(sQLiteDatabase);
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase2 = sQLiteDatabase;
            m(sQLiteDatabase2);
            throw th;
        }
        m(sQLiteDatabase);
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public DbUser f() {
        Map<String, String> metadata;
        boolean z5;
        DbUser dbUser;
        Throwable th2;
        DbUser dbUser2 = null;
        try {
            Cursor query = getReadableDatabase().query("users", null, null, null, null, null, null);
            try {
                try {
                    if (query != null) {
                        try {
                            if (query.moveToNext()) {
                                int columnIndex = query.getColumnIndex(User.JsonKeys.ID);
                                int columnIndex2 = query.getColumnIndex(ChatNotification.USER);
                                int columnIndex3 = query.getColumnIndex("end_user_id");
                                int columnIndex4 = query.getColumnIndex("metadata");
                                int columnIndex5 = query.getColumnIndex("synced");
                                int i10 = query.getInt(columnIndex);
                                String string = query.getString(columnIndex2);
                                String endUserId = query.getString(columnIndex3);
                                try {
                                    metadata = DBUtils.a(this.f41032b, query.getString(columnIndex4));
                                    z5 = true;
                                    if (query.getInt(columnIndex5) != 1) {
                                        z5 = false;
                                    }
                                    dbUser = new DbUser(0, null, null, null, false, 31, null);
                                } catch (Throwable th3) {
                                    th = th3;
                                    dbUser = dbUser2;
                                    th2 = th;
                                    try {
                                        throw th2;
                                    } catch (Throwable th4) {
                                        P4.y.A(query, th2);
                                        throw th4;
                                    }
                                }
                                try {
                                    dbUser.setId(i10);
                                    dbUser.setUserId(string);
                                    Intrinsics.c(endUserId, "endUserId");
                                    dbUser.setEndUserId(endUserId);
                                    Intrinsics.c(metadata, "metadata");
                                    dbUser.setMetadata(metadata);
                                    dbUser.setSynced(z5);
                                    Unit unit = Unit.INSTANCE;
                                    P4.y.A(query, null);
                                    return dbUser;
                                } catch (Throwable th5) {
                                    th = th5;
                                    th2 = th;
                                    throw th2;
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    }
                    Unit unit2 = Unit.INSTANCE;
                    P4.y.A(query, null);
                    return dbUser;
                } catch (Throwable th7) {
                    th = th7;
                    dbUser2 = dbUser;
                    dbUser = dbUser2;
                    th2 = th;
                    throw th2;
                }
                dbUser = null;
            } catch (Exception e10) {
                e = e10;
                dbUser2 = dbUser;
                d4.a("Failed to get user.", e);
                return dbUser2;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void a(NetworkRequest networkRequest) {
        Intrinsics.d(networkRequest, "networkRequest");
        v();
        if (t8.b(networkRequest.getTimestamp())) {
            return;
        }
        try {
            String a2 = DBUtils.a(this.f41032b, networkRequest.getRequestHeaders());
            String a10 = DBUtils.a(this.f41032b, networkRequest.getResponseHeaders());
            ContentValues contentValues = new ContentValues();
            contentValues.put("method", networkRequest.getMethod());
            contentValues.put("status_code", networkRequest.getStatusCode());
            contentValues.put("url", networkRequest.getUrl());
            contentValues.put("request_body", networkRequest.getRequestBody());
            contentValues.put("response_body", networkRequest.getResponseBody());
            contentValues.put("timestamp", networkRequest.getTimestamp());
            contentValues.put(Param.DURATION, Float.valueOf(networkRequest.getDuration()));
            contentValues.put("request_headers", a2);
            contentValues.put("response_headers", a10);
            getWritableDatabase().insert("network_requests", null, contentValues);
            g("network_requests");
        } catch (Exception e10) {
            d4.a("Failed to insert a network request.", e10);
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public InterfaceC3447i d() {
        return new f(this.f41031a.c(), this);
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public List d(String ticketId) {
        Intrinsics.d(ticketId, "ticketId");
        v();
        ArrayList arrayList = new ArrayList();
        try {
            Cursor query = getReadableDatabase().query("chat_messages", null, "ticket_id = ?", new String[]{ticketId}, null, null, "timestamp ASC");
            while (query != null) {
                try {
                    if (!query.moveToNext()) {
                        break;
                    }
                    int columnIndex = query.getColumnIndex(User.JsonKeys.ID);
                    int columnIndex2 = query.getColumnIndex("body");
                    int columnIndex3 = query.getColumnIndex("synced");
                    int columnIndex4 = query.getColumnIndex("failed");
                    int columnIndex5 = query.getColumnIndex("read");
                    int columnIndex6 = query.getColumnIndex(ChatNotification.ID);
                    int columnIndex7 = query.getColumnIndex("timestamp");
                    int columnIndex8 = query.getColumnIndex("sender_id");
                    String string = query.getString(columnIndex);
                    String string2 = query.getString(columnIndex2);
                    int i10 = query.getInt(columnIndex3);
                    int i11 = query.getInt(columnIndex4);
                    int i12 = query.getInt(columnIndex5);
                    String string3 = query.getString(columnIndex6);
                    String string4 = query.getString(columnIndex7);
                    String string5 = query.getString(columnIndex8);
                    DbChatMessage dbChatMessage = new DbChatMessage(null, null, 0, 0, 0, null, null, null, 255, null);
                    dbChatMessage.setId(string);
                    dbChatMessage.setBody(string2);
                    dbChatMessage.setSynced(i10);
                    dbChatMessage.setFailed(i11);
                    dbChatMessage.setRead(i12);
                    dbChatMessage.setTicketId(string3);
                    dbChatMessage.setTimestamp(string4);
                    dbChatMessage.setSenderId(string5);
                    arrayList.add(dbChatMessage);
                } finally {
                }
            }
            Unit unit = Unit.INSTANCE;
            P4.y.A(query, null);
            return arrayList;
        } catch (Exception e10) {
            d4.a("Failed to get chat messages.", e10);
            return arrayList;
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public DbTicket e(String ticketId) {
        DbTicket dbTicket;
        Throwable th2;
        Intrinsics.d(ticketId, "ticketId");
        DbTicket dbTicket2 = null;
        try {
            Cursor query = getReadableDatabase().query("tickets", null, "id = ?", new String[]{ticketId}, null, null, null);
            try {
                try {
                    if (query != null) {
                        try {
                            if (query.moveToNext()) {
                                int columnIndex = query.getColumnIndex(User.JsonKeys.ID);
                                int columnIndex2 = query.getColumnIndex("screenshot");
                                int columnIndex3 = query.getColumnIndex("time");
                                int columnIndex4 = query.getColumnIndex("title");
                                int columnIndex5 = query.getColumnIndex("type");
                                int columnIndex6 = query.getColumnIndex("last_activity");
                                int columnIndex7 = query.getColumnIndex("synced_read");
                                String string = query.getString(columnIndex);
                                String string2 = query.getString(columnIndex2);
                                String string3 = query.getString(columnIndex3);
                                String string4 = query.getString(columnIndex4);
                                String string5 = query.getString(columnIndex5);
                                String string6 = query.getString(columnIndex6);
                                int i10 = query.getInt(columnIndex7);
                                dbTicket = new DbTicket(null, null, null, null, null, null, 0, 127, null);
                                try {
                                    dbTicket.setId(string);
                                    dbTicket.setScreenshot(string2);
                                    dbTicket.setTime(string3);
                                    dbTicket.setTitle(string4);
                                    dbTicket.setType(string5);
                                    dbTicket.setLastActivity(string6);
                                    dbTicket.setSyncedRead(i10);
                                    Unit unit = Unit.INSTANCE;
                                    P4.y.A(query, null);
                                    return dbTicket;
                                } catch (Throwable th3) {
                                    th = th3;
                                    th2 = th;
                                    try {
                                        throw th2;
                                    } catch (Throwable th4) {
                                        try {
                                            P4.y.A(query, th2);
                                            throw th4;
                                        } catch (Exception e10) {
                                            e = e10;
                                            d4.a("Failed to get ticket.", e);
                                            return dbTicket;
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            dbTicket = dbTicket2;
                            th2 = th;
                            throw th2;
                        }
                    }
                    P4.y.A(query, null);
                    return dbTicket;
                } catch (Exception e11) {
                    e = e11;
                    dbTicket2 = dbTicket;
                    dbTicket = dbTicket2;
                    d4.a("Failed to get ticket.", e);
                    return dbTicket;
                }
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th6) {
                th = th6;
                dbTicket2 = dbTicket;
                dbTicket = dbTicket2;
                th2 = th;
                throw th2;
            }
            dbTicket = null;
        } catch (Exception e12) {
            e = e12;
        }
    }

    private final void m(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.endTransaction();
            } catch (Exception e10) {
                d4.a("Failed to end transaction.", e10);
            }
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public InterfaceC3447i c() {
        return new b(this.f41031a.a(), this);
    }

    private final void g(String str) {
        String str2;
        Cursor cursor = null;
        try {
            try {
                cursor = getReadableDatabase().rawQuery("SELECT id, timestamp FROM " + str + " ORDER BY timestamp DESC LIMIT 1000;", null);
                if (cursor != null && cursor.moveToLast()) {
                    str2 = cursor.getString(cursor.getColumnIndex("timestamp"));
                    Intrinsics.c(str2, "c.getString(timestampIndex)");
                } else {
                    str2 = "";
                }
                b(str, str2);
                if (cursor == null) {
                    return;
                }
            } catch (Exception e10) {
                d4.a("Failed to delete rows from database: " + str, e10);
                if (cursor == null) {
                    return;
                }
            }
            cursor.close();
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public DbChatMessage c(String messageId) {
        DbChatMessage dbChatMessage;
        Throwable th2;
        Intrinsics.d(messageId, "messageId");
        DbChatMessage dbChatMessage2 = null;
        try {
            Cursor query = getReadableDatabase().query("chat_messages", null, "id = ?", new String[]{messageId}, null, null, null);
            try {
                try {
                    if (query != null) {
                        try {
                            if (query.moveToNext()) {
                                int columnIndex = query.getColumnIndex(User.JsonKeys.ID);
                                int columnIndex2 = query.getColumnIndex("body");
                                int columnIndex3 = query.getColumnIndex("synced");
                                int columnIndex4 = query.getColumnIndex("failed");
                                int columnIndex5 = query.getColumnIndex("read");
                                int columnIndex6 = query.getColumnIndex(ChatNotification.ID);
                                int columnIndex7 = query.getColumnIndex("timestamp");
                                int columnIndex8 = query.getColumnIndex("sender_id");
                                String string = query.getString(columnIndex);
                                String string2 = query.getString(columnIndex2);
                                int i10 = query.getInt(columnIndex3);
                                int i11 = query.getInt(columnIndex4);
                                int i12 = query.getInt(columnIndex5);
                                String string3 = query.getString(columnIndex6);
                                String string4 = query.getString(columnIndex7);
                                String string5 = query.getString(columnIndex8);
                                dbChatMessage = new DbChatMessage(null, null, 0, 0, 0, null, null, null, 255, null);
                                try {
                                    dbChatMessage.setId(string);
                                    dbChatMessage.setBody(string2);
                                    dbChatMessage.setSynced(i10);
                                    dbChatMessage.setFailed(i11);
                                    dbChatMessage.setRead(i12);
                                    dbChatMessage.setTicketId(string3);
                                    dbChatMessage.setTimestamp(string4);
                                    dbChatMessage.setSenderId(string5);
                                    Unit unit = Unit.INSTANCE;
                                    P4.y.A(query, null);
                                    return dbChatMessage;
                                } catch (Throwable th3) {
                                    th = th3;
                                    th2 = th;
                                    try {
                                        throw th2;
                                    } catch (Throwable th4) {
                                        try {
                                            P4.y.A(query, th2);
                                            throw th4;
                                        } catch (Exception e10) {
                                            e = e10;
                                            d4.a("Failed to get chat message.", e);
                                            return dbChatMessage;
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            dbChatMessage = dbChatMessage2;
                            th2 = th;
                            throw th2;
                        }
                    }
                    P4.y.A(query, null);
                    return dbChatMessage;
                } catch (Exception e11) {
                    e = e11;
                    dbChatMessage2 = dbChatMessage;
                    dbChatMessage = dbChatMessage2;
                    d4.a("Failed to get chat message.", e);
                    return dbChatMessage;
                }
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th6) {
                th = th6;
                dbChatMessage2 = dbChatMessage;
                dbChatMessage = dbChatMessage2;
                th2 = th;
                throw th2;
            }
            dbChatMessage = null;
        } catch (Exception e12) {
            e = e12;
        }
    }

    private final void b(String str, String str2) {
        getWritableDatabase().delete(str, "timestamp < ?", new String[]{str2});
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void a(ActivityEvent activityEvent) {
        Intrinsics.d(activityEvent, "activityEvent");
        v();
        if (t8.b(activityEvent.getTimestamp())) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("view_controller", activityEvent.getActivity());
            contentValues.put("method", activityEvent.getMethod());
            contentValues.put("timestamp", activityEvent.getTimestamp());
            getWritableDatabase().insert("view_controller_history_events", null, contentValues);
            g("view_controller_history_events");
        } catch (Exception e10) {
            d4.a("Failed to insert activity event.", e10);
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void a(SystemEvent systemEvent) {
        Intrinsics.d(systemEvent, "systemEvent");
        v();
        if (t8.b(systemEvent.getTimestamp())) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", systemEvent.getState());
            contentValues.put("timestamp", systemEvent.getTimestamp());
            getWritableDatabase().insert("system_events", null, contentValues);
            g("system_events");
        } catch (Exception e10) {
            d4.a("Failed to insert a system event.", e10);
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void a(LogEvent logEvent) {
        Intrinsics.d(logEvent, "logEvent");
        v();
        if (t8.b(logEvent.getTimestamp())) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("message", logEvent.getMessage());
            contentValues.put("level", logEvent.getLevel());
            contentValues.put("timestamp", logEvent.getTimestamp());
            getWritableDatabase().insert("log_events", null, contentValues);
            g("log_events");
        } catch (Exception e10) {
            d4.a("Failed to insert a log event.", e10);
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void a(NotificationEventResource notificationEventResource) {
        Intrinsics.d(notificationEventResource, "notificationEventResource");
        v();
        if (t8.b(notificationEventResource.getTimestamp())) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("title", notificationEventResource.getTitle());
            contentValues.put("description", notificationEventResource.getDescription());
            contentValues.put("timestamp", notificationEventResource.getTimestamp());
            getWritableDatabase().insert("notification_events", null, contentValues);
            g("notification_events");
        } catch (Exception e10) {
            d4.a("Failed to insert a notification event.", e10);
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public InterfaceC3447i a(String ticketId) {
        Intrinsics.d(ticketId, "ticketId");
        return new e(this.f41031a.c(), this, ticketId);
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void a(List tickets) {
        SQLiteDatabase sQLiteDatabase;
        Intrinsics.d(tickets, "tickets");
        if (tickets.isEmpty()) {
            return;
        }
        v();
        SQLiteDatabase sQLiteDatabase2 = null;
        try {
            try {
                sQLiteDatabase = getWritableDatabase();
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            sQLiteDatabase.beginTransaction();
            Iterator it = tickets.iterator();
            while (it.hasNext()) {
                DbTicket dbTicket = (DbTicket) it.next();
                String id2 = dbTicket.getId();
                String screenshot = dbTicket.getScreenshot();
                String time = dbTicket.getTime();
                String title = dbTicket.getTitle();
                String type = dbTicket.getType();
                String lastActivity = dbTicket.getLastActivity();
                int syncedRead = dbTicket.getSyncedRead();
                ContentValues contentValues = new ContentValues();
                contentValues.put(User.JsonKeys.ID, id2);
                contentValues.put("screenshot", screenshot);
                contentValues.put("time", time);
                contentValues.put("title", title);
                contentValues.put("type", type);
                contentValues.put("last_activity", lastActivity);
                contentValues.put("synced_read", Integer.valueOf(syncedRead));
                sQLiteDatabase.insertWithOnConflict("tickets", null, contentValues, 5);
            }
            sQLiteDatabase.setTransactionSuccessful();
            AbstractC2766m1.a(this.f41031a.c());
        } catch (Exception e11) {
            e = e11;
            sQLiteDatabase2 = sQLiteDatabase;
            d4.a("Failed to insert tickets.", e);
            sQLiteDatabase = sQLiteDatabase2;
            m(sQLiteDatabase);
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase2 = sQLiteDatabase;
            m(sQLiteDatabase2);
            throw th;
        }
        m(sQLiteDatabase);
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void a(String ticketId, String lastActivity) {
        Intrinsics.d(ticketId, "ticketId");
        Intrinsics.d(lastActivity, "lastActivity");
        v();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("last_activity", lastActivity);
            getWritableDatabase().update("tickets", contentValues, "id = ?", new String[]{ticketId});
            AbstractC2766m1.a(this.f41031a.c());
        } catch (Exception e10) {
            d4.a("Failed to update ticket last activity.", e10);
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void a(String ticketId, boolean z5) {
        Intrinsics.d(ticketId, "ticketId");
        v();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("synced_read", Boolean.valueOf(z5));
            getWritableDatabase().update("tickets", contentValues, "id = ?", new String[]{ticketId});
            AbstractC2766m1.a(this.f41031a.c());
        } catch (Exception e10) {
            d4.a("Failed to update ticket read synced.", e10);
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void a(DbChatMessage chatMessage) {
        Intrinsics.d(chatMessage, "chatMessage");
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(User.JsonKeys.ID, chatMessage.getId());
            contentValues.put("body", chatMessage.getBody());
            contentValues.put("synced", Integer.valueOf(chatMessage.getSynced()));
            contentValues.put("failed", Integer.valueOf(chatMessage.getFailed()));
            contentValues.put("read", Integer.valueOf(chatMessage.getRead()));
            contentValues.put(ChatNotification.ID, chatMessage.getTicketId());
            contentValues.put("timestamp", chatMessage.getTimestamp());
            contentValues.put("sender_id", chatMessage.getSenderId());
            getWritableDatabase().insertWithOnConflict("chat_messages", null, contentValues, 5);
            AbstractC2766m1.a(this.f41031a.a());
        } catch (Exception e10) {
            d4.a("Failed to insert chat message.", e10);
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void a(String messageIdToDelete, DbChatMessage newMessage) {
        SQLiteDatabase sQLiteDatabase;
        Intrinsics.d(messageIdToDelete, "messageIdToDelete");
        Intrinsics.d(newMessage, "newMessage");
        v();
        SQLiteDatabase sQLiteDatabase2 = null;
        try {
            try {
                sQLiteDatabase = getWritableDatabase();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e10) {
            e = e10;
        }
        try {
            sQLiteDatabase.beginTransaction();
            sQLiteDatabase.delete("chat_messages", "id = ?", new String[]{messageIdToDelete});
            ContentValues contentValues = new ContentValues();
            contentValues.put(User.JsonKeys.ID, newMessage.getId());
            contentValues.put("body", newMessage.getBody());
            contentValues.put("synced", Integer.valueOf(newMessage.getSynced()));
            contentValues.put("failed", Integer.valueOf(newMessage.getFailed()));
            contentValues.put("read", Integer.valueOf(newMessage.getRead()));
            contentValues.put(ChatNotification.ID, newMessage.getTicketId());
            contentValues.put("timestamp", newMessage.getTimestamp());
            contentValues.put("sender_id", newMessage.getSenderId());
            getWritableDatabase().insertWithOnConflict("chat_messages", null, contentValues, 5);
            sQLiteDatabase.setTransactionSuccessful();
            AbstractC2766m1.a(this.f41031a.a());
        } catch (Exception e11) {
            e = e11;
            sQLiteDatabase2 = sQLiteDatabase;
            d4.a("Failed to insert console log events.", e);
            sQLiteDatabase = sQLiteDatabase2;
            m(sQLiteDatabase);
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase2 = sQLiteDatabase;
            m(sQLiteDatabase2);
            throw th;
        }
        m(sQLiteDatabase);
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public InterfaceC3447i a() {
        return new g(this.f41031a.d(), this);
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2758k1
    public void a(DbUser user) {
        Intrinsics.d(user, "user");
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(User.JsonKeys.ID, Integer.valueOf(user.getId()));
            contentValues.put(ChatNotification.USER, user.getUserId());
            contentValues.put("end_user_id", user.getEndUserId());
            contentValues.put("metadata", DBUtils.a(this.f41032b, user.getMetadata()));
            contentValues.put("synced", Integer.valueOf(user.isSynced() ? 1 : 0));
            getWritableDatabase().insertWithOnConflict("users", null, contentValues, 5);
            AbstractC2766m1.a(this.f41031a.d());
        } catch (Exception e10) {
            d4.a("Failed to insert user.", e10);
        }
    }
}
