package com.deliveryhero.perseus.data.local;

import A.B;
import Nj.a;
import Rj.x;
import android.content.Context;
import androidx.room.I;
import b2.InterfaceC1445h;
import com.deliveryhero.perseus.di.LoggerModule;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import dl.AbstractC3026C;
import dl.C3025B;
import dl.J;
import f2.AbstractC3257g;
import f2.C3255e;
import java.io.IOException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.w;
import za.f;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0011\u0010\u000fJ\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\f\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0013\u0010\u000fJ\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\f\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0015\u0010\u000fJ \u0010\u0017\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u0019\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001b\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ \u0010\u001d\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010\u001f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u001f\u0010 J,\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060!2\u0006\u0010\f\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060!H\u0086@¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b$\u0010%J\u001e\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010'0&H\u0096@¢\u0006\u0004\b(\u0010%J\u0018\u0010)\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b)\u0010\u000fJ \u0010)\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\rH\u0096@¢\u0006\u0004\b)\u0010\u0018J \u0010+\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b+\u0010\u001eJ \u0010,\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b,\u0010\u001aJ \u0010-\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b-\u0010\u001cJ\u001a\u0010.\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b.\u0010\u000fJ$\u0010.\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b.\u0010 J \u0010/\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010!2\u0006\u0010\f\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b/\u0010\u000fJ \u00101\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00062\u0006\u00100\u001a\u00020\rH\u0096@¢\u0006\u0004\b1\u0010\u0018J \u00102\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b2\u0010\u001eJ \u00103\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b3\u0010\u001aJ \u00104\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b4\u0010\u001cJ \u00105\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b5\u0010 J&\u00106\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00062\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060!H\u0096@¢\u0006\u0004\b6\u0010#J\u001c\u00107\u001a\u00020\u00032\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0096@¢\u0006\u0004\b7\u00108J\u0012\u00109\u001a\u0004\u0018\u00010\u0003H\u0082@¢\u0006\u0004\b9\u0010%J,\u0010;\u001a\u00028\u0000\"\u0004\b\u0000\u0010:2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0016\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b;\u0010<J,\u0010=\u001a\u00020\u0003\"\u0004\b\u0000\u0010:2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u00100\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b=\u0010<J4\u0010A\u001a\u00028\u0000\"\u0004\b\u0000\u0010:2\u0006\u0010>\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00028\u00002\f\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000?H\u0082\b¢\u0006\u0004\bA\u0010BR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010CR%\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00030D*\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H¨\u0006J"}, d2 = {"Lcom/deliveryhero/perseus/data/local/UnencryptedSharedPreferencesLocalStorage;", "Lcom/deliveryhero/perseus/data/local/LocalStorage;", "Lf2/e;", "Lf2/g;", "Landroid/content/Context;", "context", "", "storageName", "Ldl/C;", "ioDispatcher", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ldl/C;)V", "key", "", "getBooleanOrNull", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getIntOrNull", "", "getLongOrNull", "", "getFloatOrNull", "fallbackValue", "getBooleanOrPut", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getIntOrPut", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLongOrPut", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFloatOrPut", "(Ljava/lang/String;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStringOrPut", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getStringSetOrPut", "(Ljava/lang/String;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "getAll", "getBoolean", "defaultValue", "getFloat", "getInt", "getLong", "getString", "getStringSet", AppMeasurementSdk.ConditionalUserProperty.VALUE, "putBoolean", "putFloat", "putInt", "putLong", "putString", "putStringSet", "remove", "(Lf2/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "snapshot", "T", "getOrPut", "(Lf2/e;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeIntoDataStore", "operationName", "Lkotlin/Function0;", "operation", "runCatching", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Landroid/content/Context;", "Lb2/h;", "perseusDataStore$delegate", "LNj/a;", "getPerseusDataStore", "(Landroid/content/Context;)Lb2/h;", "perseusDataStore", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class UnencryptedSharedPreferencesLocalStorage implements LocalStorage<C3255e, AbstractC3257g> {
    static final /* synthetic */ x[] $$delegatedProperties = {w.f50902a.i(new q(UnencryptedSharedPreferencesLocalStorage.class, "perseusDataStore", "getPerseusDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;"))};
    private final Context context;

    /* renamed from: perseusDataStore$delegate, reason: from kotlin metadata */
    private final a perseusDataStore;

    public UnencryptedSharedPreferencesLocalStorage(Context context, String storageName, AbstractC3026C ioDispatcher) {
        Intrinsics.d(context, "context");
        Intrinsics.d(storageName, "storageName");
        Intrinsics.d(ioDispatcher, "ioDispatcher");
        this.context = context;
        C3025B c3025b = AbstractC3026C.f42928a;
        this.perseusDataStore = I.u1(storageName, null, null, J.b(ioDispatcher.R(1).plus(J.d())), 6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object getOrPut(f2.C3255e r9, T r10, kotlin.coroutines.Continuation<? super T> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getOrPut$1
            if (r0 == 0) goto L13
            r0 = r11
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getOrPut$1 r0 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getOrPut$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getOrPut$1 r0 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getOrPut$1
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L44
            if (r2 != r3) goto L3c
            java.lang.Object r9 = r0.L$4
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r0.L$3
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage r10 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage) r10
            java.lang.Object r10 = r0.L$2
            kotlin.jvm.internal.Ref$ObjectRef r10 = (kotlin.jvm.internal.Ref.ObjectRef) r10
            java.lang.Object r0 = r0.L$0
            f2.e r0 = (f2.C3255e) r0
            kotlin.ResultKt.a(r11)     // Catch: java.io.IOException -> L3a
            goto L7c
        L3a:
            r11 = move-exception
            goto L83
        L3c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L44:
            kotlin.ResultKt.a(r11)
            kotlin.jvm.internal.Ref$ObjectRef r11 = new kotlin.jvm.internal.Ref$ObjectRef
            r11.<init>()
            r11.f50892a = r10
            java.lang.String r2 = r9.f44413a
            java.lang.String r5 = "getOrPut of "
            java.lang.String r2 = Rh.C.p(r5, r2)
            android.content.Context r5 = r8.context     // Catch: java.io.IOException -> L7f
            b2.h r5 = r8.getPerseusDataStore(r5)     // Catch: java.io.IOException -> L7f
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getOrPut$2$1 r6 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getOrPut$2$1     // Catch: java.io.IOException -> L7f
            r7 = 0
            r6.<init>(r9, r10, r11, r7)     // Catch: java.io.IOException -> L7f
            r0.L$0 = r7     // Catch: java.io.IOException -> L7f
            r0.L$1 = r7     // Catch: java.io.IOException -> L7f
            r0.L$2 = r11     // Catch: java.io.IOException -> L7f
            r0.L$3 = r7     // Catch: java.io.IOException -> L7f
            r0.L$4 = r2     // Catch: java.io.IOException -> L7f
            r0.I$0 = r4     // Catch: java.io.IOException -> L7f
            r0.I$1 = r4     // Catch: java.io.IOException -> L7f
            r0.label = r3     // Catch: java.io.IOException -> L7f
            java.lang.Object r9 = A2.k.o(r5, r6, r0)     // Catch: java.io.IOException -> L7f
            if (r9 != r1) goto L79
            return r1
        L79:
            r10 = r11
            r11 = r9
            r9 = r2
        L7c:
            f2.g r11 = (f2.AbstractC3257g) r11     // Catch: java.io.IOException -> L3a
            goto L94
        L7f:
            r9 = move-exception
            r10 = r11
            r11 = r9
            r9 = r2
        L83:
            com.deliveryhero.perseus.di.LoggerModule r0 = com.deliveryhero.perseus.di.LoggerModule.INSTANCE
            com.deliveryhero.perseus.logger.PerseusLogger r0 = r0.getPerseusLogger()
            java.lang.String r1 = "Perseus storage "
            java.lang.String r2 = " failed, value not persisted"
            java.lang.String r9 = A.B.m(r1, r9, r2)
            r0.w(r9, r11, r4)
        L94:
            java.lang.Object r9 = r10.f50892a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage.getOrPut(f2.e, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final InterfaceC1445h getPerseusDataStore(Context context) {
        return (InterfaceC1445h) this.perseusDataStore.getValue(context, $$delegatedProperties[0]);
    }

    private final <T> T runCatching(String operationName, T fallbackValue, Function0<? extends T> operation) {
        try {
            return operation.invoke();
        } catch (IOException e10) {
            LoggerModule.INSTANCE.getPerseusLogger().w(B.m("Perseus storage ", operationName, " failed, value not persisted"), e10, false);
            return fallbackValue;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object snapshot(kotlin.coroutines.Continuation<? super f2.AbstractC3257g> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$snapshot$1
            if (r0 == 0) goto L13
            r0 = r7
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$snapshot$1 r0 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$snapshot$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$snapshot$1 r0 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$snapshot$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            r5 = 0
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r1 = r0.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.L$0
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage r0 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage) r0
            kotlin.ResultKt.a(r7)     // Catch: java.io.IOException -> L33
            goto L5f
        L33:
            r7 = move-exception
            goto L65
        L35:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L3d:
            kotlin.ResultKt.a(r7)
            java.lang.String r7 = "snapshot"
            android.content.Context r2 = r6.context     // Catch: java.io.IOException -> L62
            b2.h r2 = r6.getPerseusDataStore(r2)     // Catch: java.io.IOException -> L62
            gl.i r2 = r2.getData()     // Catch: java.io.IOException -> L62
            r0.L$0 = r5     // Catch: java.io.IOException -> L62
            r0.L$1 = r7     // Catch: java.io.IOException -> L62
            r0.I$0 = r4     // Catch: java.io.IOException -> L62
            r0.I$1 = r4     // Catch: java.io.IOException -> L62
            r0.label = r3     // Catch: java.io.IOException -> L62
            java.lang.Object r0 = gl.a0.n(r2, r0)     // Catch: java.io.IOException -> L62
            if (r0 != r1) goto L5d
            return r1
        L5d:
            r1 = r7
            r7 = r0
        L5f:
            f2.g r7 = (f2.AbstractC3257g) r7     // Catch: java.io.IOException -> L33
            return r7
        L62:
            r0 = move-exception
            r1 = r7
            r7 = r0
        L65:
            com.deliveryhero.perseus.di.LoggerModule r0 = com.deliveryhero.perseus.di.LoggerModule.INSTANCE
            com.deliveryhero.perseus.logger.PerseusLogger r0 = r0.getPerseusLogger()
            java.lang.String r2 = "Perseus storage "
            java.lang.String r3 = " failed, value not persisted"
            java.lang.String r1 = A.B.m(r2, r1, r3)
            r0.w(r1, r7, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage.snapshot(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object writeIntoDataStore(f2.C3255e r9, T r10, kotlin.coroutines.Continuation<? super f2.AbstractC3257g> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$writeIntoDataStore$1
            if (r0 == 0) goto L13
            r0 = r11
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$writeIntoDataStore$1 r0 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$writeIntoDataStore$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$writeIntoDataStore$1 r0 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$writeIntoDataStore$1
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L44
            if (r2 != r3) goto L3c
            java.lang.Object r9 = r0.L$4
            f2.g r9 = (f2.AbstractC3257g) r9
            java.lang.Object r10 = r0.L$3
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r1 = r0.L$2
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage r1 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage) r1
            java.lang.Object r0 = r0.L$0
            f2.e r0 = (f2.C3255e) r0
            kotlin.ResultKt.a(r11)     // Catch: java.io.IOException -> L3a
            goto L7a
        L3a:
            r11 = move-exception
            goto L81
        L3c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L44:
            kotlin.ResultKt.a(r11)
            java.lang.String r11 = r9.f44413a
            java.lang.String r2 = "write of "
            java.lang.String r11 = Rh.C.p(r2, r11)
            f2.b r2 = new f2.b
            r2.<init>(r3)
            android.content.Context r5 = r8.context     // Catch: java.io.IOException -> L7d
            b2.h r5 = r8.getPerseusDataStore(r5)     // Catch: java.io.IOException -> L7d
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$writeIntoDataStore$2$1 r6 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$writeIntoDataStore$2$1     // Catch: java.io.IOException -> L7d
            r7 = 0
            r6.<init>(r9, r10, r7)     // Catch: java.io.IOException -> L7d
            r0.L$0 = r7     // Catch: java.io.IOException -> L7d
            r0.L$1 = r7     // Catch: java.io.IOException -> L7d
            r0.L$2 = r7     // Catch: java.io.IOException -> L7d
            r0.L$3 = r11     // Catch: java.io.IOException -> L7d
            r0.L$4 = r2     // Catch: java.io.IOException -> L7d
            r0.I$0 = r4     // Catch: java.io.IOException -> L7d
            r0.I$1 = r4     // Catch: java.io.IOException -> L7d
            r0.label = r3     // Catch: java.io.IOException -> L7d
            java.lang.Object r9 = A2.k.o(r5, r6, r0)     // Catch: java.io.IOException -> L7d
            if (r9 != r1) goto L77
            return r1
        L77:
            r10 = r11
            r11 = r9
            r9 = r2
        L7a:
            f2.g r11 = (f2.AbstractC3257g) r11     // Catch: java.io.IOException -> L3a
            return r11
        L7d:
            r9 = move-exception
            r10 = r11
            r11 = r9
            r9 = r2
        L81:
            com.deliveryhero.perseus.di.LoggerModule r0 = com.deliveryhero.perseus.di.LoggerModule.INSTANCE
            com.deliveryhero.perseus.logger.PerseusLogger r0 = r0.getPerseusLogger()
            java.lang.String r1 = "Perseus storage "
            java.lang.String r2 = " failed, value not persisted"
            java.lang.String r10 = A.B.m(r1, r10, r2)
            r0.w(r10, r11, r4)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage.writeIntoDataStore(f2.e, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object clearAll(kotlin.coroutines.Continuation<? super f2.AbstractC3257g> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$clearAll$1
            if (r0 == 0) goto L13
            r0 = r9
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$clearAll$1 r0 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$clearAll$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$clearAll$1 r0 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$clearAll$1
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r1 = r0.L$2
            f2.g r1 = (f2.AbstractC3257g) r1
            java.lang.Object r2 = r0.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r0 = r0.L$0
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage r0 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage) r0
            kotlin.ResultKt.a(r9)     // Catch: java.io.IOException -> L36
            goto L6b
        L36:
            r9 = move-exception
            goto L71
        L38:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L40:
            kotlin.ResultKt.a(r9)
            java.lang.String r2 = "clearAll"
            f2.b r9 = new f2.b
            r9.<init>(r3)
            android.content.Context r5 = r8.context     // Catch: java.io.IOException -> L6e
            b2.h r5 = r8.getPerseusDataStore(r5)     // Catch: java.io.IOException -> L6e
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$clearAll$2$1 r6 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$clearAll$2$1     // Catch: java.io.IOException -> L6e
            r7 = 0
            r6.<init>(r7)     // Catch: java.io.IOException -> L6e
            r0.L$0 = r7     // Catch: java.io.IOException -> L6e
            r0.L$1 = r2     // Catch: java.io.IOException -> L6e
            r0.L$2 = r9     // Catch: java.io.IOException -> L6e
            r0.I$0 = r4     // Catch: java.io.IOException -> L6e
            r0.I$1 = r4     // Catch: java.io.IOException -> L6e
            r0.label = r3     // Catch: java.io.IOException -> L6e
            java.lang.Object r0 = A2.k.o(r5, r6, r0)     // Catch: java.io.IOException -> L6e
            if (r0 != r1) goto L69
            return r1
        L69:
            r1 = r9
            r9 = r0
        L6b:
            f2.g r9 = (f2.AbstractC3257g) r9     // Catch: java.io.IOException -> L36
            return r9
        L6e:
            r0 = move-exception
            r1 = r9
            r9 = r0
        L71:
            com.deliveryhero.perseus.di.LoggerModule r0 = com.deliveryhero.perseus.di.LoggerModule.INSTANCE
            com.deliveryhero.perseus.logger.PerseusLogger r0 = r0.getPerseusLogger()
            java.lang.String r3 = "Perseus storage "
            java.lang.String r5 = " failed, value not persisted"
            java.lang.String r2 = A.B.m(r3, r2, r5)
            r0.w(r2, r9, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage.clearAll(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getAll(kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, ? extends java.lang.Object>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getAll$1
            if (r0 == 0) goto L13
            r0 = r5
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getAll$1 r0 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getAll$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getAll$1 r0 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getAll$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)
            goto L3d
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.a(r5)
            r0.label = r3
            java.lang.Object r5 = r4.snapshot(r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            f2.g r5 = (f2.AbstractC3257g) r5
            if (r5 == 0) goto L79
            java.util.Map r5 = r5.a()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            int r1 = r5.size()
            int r1 = kotlin.collections.z.l(r1)
            r0.<init>(r1)
            java.util.Set r5 = r5.entrySet()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L5c:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L78
            java.lang.Object r1 = r5.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            f2.e r2 = (f2.C3255e) r2
            java.lang.String r2 = r2.f44413a
            java.lang.Object r1 = r1.getValue()
            r0.put(r2, r1)
            goto L5c
        L78:
            return r0
        L79:
            kotlin.collections.t r5 = kotlin.collections.t.f50853a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage.getAll(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getBoolean(java.lang.String r5, kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getBoolean$1
            if (r0 == 0) goto L13
            r0 = r6
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getBoolean$1 r0 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getBoolean$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getBoolean$1 r0 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getBoolean$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.a(r6)
            goto L44
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.a(r6)
            r6 = 0
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r6 = r4.getBooleanOrNull(r5, r0)
            if (r6 != r1) goto L44
            return r1
        L44:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            if (r6 == 0) goto L4d
            boolean r5 = r6.booleanValue()
            goto L4e
        L4d:
            r5 = 0
        L4e:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage.getBoolean(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getBooleanOrNull(java.lang.String r5, kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getBooleanOrNull$1
            if (r0 == 0) goto L13
            r0 = r6
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getBooleanOrNull$1 r0 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getBooleanOrNull$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getBooleanOrNull$1 r0 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getBooleanOrNull$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.a(r6)
            goto L43
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.a(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.snapshot(r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            f2.g r6 = (f2.AbstractC3257g) r6
            if (r6 == 0) goto L52
            f2.e r5 = za.f.w(r5)
            java.lang.Object r5 = r6.b(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            return r5
        L52:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage.getBooleanOrNull(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object getBooleanOrPut(String str, boolean z5, Continuation<? super Boolean> continuation) {
        return getOrPut(f.w(str), Boolean.valueOf(z5), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getFloat(java.lang.String r5, float r6, kotlin.coroutines.Continuation<? super java.lang.Float> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getFloat$1
            if (r0 == 0) goto L13
            r0 = r7
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getFloat$1 r0 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getFloat$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getFloat$1 r0 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getFloat$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            float r6 = r0.F$0
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.a(r7)
            goto L48
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.a(r7)
            r7 = 0
            r0.L$0 = r7
            r0.F$0 = r6
            r0.label = r3
            java.lang.Object r7 = r4.getFloatOrNull(r5, r0)
            if (r7 != r1) goto L48
            return r1
        L48:
            java.lang.Float r7 = (java.lang.Float) r7
            if (r7 == 0) goto L50
            float r6 = r7.floatValue()
        L50:
            java.lang.Float r5 = new java.lang.Float
            r5.<init>(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage.getFloat(java.lang.String, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getFloatOrNull(java.lang.String r5, kotlin.coroutines.Continuation<? super java.lang.Float> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getFloatOrNull$1
            if (r0 == 0) goto L13
            r0 = r6
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getFloatOrNull$1 r0 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getFloatOrNull$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getFloatOrNull$1 r0 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getFloatOrNull$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.a(r6)
            goto L43
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.a(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.snapshot(r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            f2.g r6 = (f2.AbstractC3257g) r6
            if (r6 == 0) goto L52
            f2.e r5 = za.f.R(r5)
            java.lang.Object r5 = r6.b(r5)
            java.lang.Float r5 = (java.lang.Float) r5
            return r5
        L52:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage.getFloatOrNull(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object getFloatOrPut(String str, float f6, Continuation<? super Float> continuation) {
        return getOrPut(f.R(str), new Float(f6), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getInt(java.lang.String r5, int r6, kotlin.coroutines.Continuation<? super java.lang.Integer> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getInt$1
            if (r0 == 0) goto L13
            r0 = r7
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getInt$1 r0 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getInt$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getInt$1 r0 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getInt$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            int r6 = r0.I$0
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.a(r7)
            goto L48
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.a(r7)
            r7 = 0
            r0.L$0 = r7
            r0.I$0 = r6
            r0.label = r3
            java.lang.Object r7 = r4.getIntOrNull(r5, r0)
            if (r7 != r1) goto L48
            return r1
        L48:
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r7 == 0) goto L50
            int r6 = r7.intValue()
        L50:
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage.getInt(java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getIntOrNull(java.lang.String r5, kotlin.coroutines.Continuation<? super java.lang.Integer> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getIntOrNull$1
            if (r0 == 0) goto L13
            r0 = r6
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getIntOrNull$1 r0 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getIntOrNull$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getIntOrNull$1 r0 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getIntOrNull$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.a(r6)
            goto L43
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.a(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.snapshot(r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            f2.g r6 = (f2.AbstractC3257g) r6
            if (r6 == 0) goto L52
            f2.e r5 = za.f.j0(r5)
            java.lang.Object r5 = r6.b(r5)
            java.lang.Integer r5 = (java.lang.Integer) r5
            return r5
        L52:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage.getIntOrNull(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object getIntOrPut(String str, int i10, Continuation<? super Integer> continuation) {
        return getOrPut(f.j0(str), new Integer(i10), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getLong(java.lang.String r5, long r6, kotlin.coroutines.Continuation<? super java.lang.Long> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getLong$1
            if (r0 == 0) goto L13
            r0 = r8
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getLong$1 r0 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getLong$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getLong$1 r0 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getLong$1
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            long r6 = r0.J$0
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.a(r8)
            goto L48
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.a(r8)
            r8 = 0
            r0.L$0 = r8
            r0.J$0 = r6
            r0.label = r3
            java.lang.Object r8 = r4.getLongOrNull(r5, r0)
            if (r8 != r1) goto L48
            return r1
        L48:
            java.lang.Long r8 = (java.lang.Long) r8
            if (r8 == 0) goto L50
            long r6 = r8.longValue()
        L50:
            java.lang.Long r5 = new java.lang.Long
            r5.<init>(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage.getLong(java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getLongOrNull(java.lang.String r5, kotlin.coroutines.Continuation<? super java.lang.Long> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getLongOrNull$1
            if (r0 == 0) goto L13
            r0 = r6
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getLongOrNull$1 r0 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getLongOrNull$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getLongOrNull$1 r0 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getLongOrNull$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.a(r6)
            goto L43
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.a(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.snapshot(r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            f2.g r6 = (f2.AbstractC3257g) r6
            if (r6 == 0) goto L52
            f2.e r5 = za.f.m0(r5)
            java.lang.Object r5 = r6.b(r5)
            java.lang.Long r5 = (java.lang.Long) r5
            return r5
        L52:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage.getLongOrNull(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object getLongOrPut(String str, long j10, Continuation<? super Long> continuation) {
        return getOrPut(f.m0(str), new Long(j10), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getString(java.lang.String r5, kotlin.coroutines.Continuation<? super java.lang.String> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getString$1
            if (r0 == 0) goto L13
            r0 = r6
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getString$1 r0 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getString$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getString$1 r0 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getString$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.a(r6)
            goto L43
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.a(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.snapshot(r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            f2.g r6 = (f2.AbstractC3257g) r6
            if (r6 == 0) goto L52
            f2.e r5 = za.f.y0(r5)
            java.lang.Object r5 = r6.b(r5)
            java.lang.String r5 = (java.lang.String) r5
            return r5
        L52:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage.getString(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object getStringOrPut(String str, String str2, Continuation<? super String> continuation) {
        return getOrPut(f.y0(str), str2, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getStringSet(java.lang.String r5, kotlin.coroutines.Continuation<? super java.util.Set<java.lang.String>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getStringSet$1
            if (r0 == 0) goto L13
            r0 = r6
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getStringSet$1 r0 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getStringSet$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getStringSet$1 r0 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getStringSet$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.a(r6)
            goto L43
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.a(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.snapshot(r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            f2.g r6 = (f2.AbstractC3257g) r6
            if (r6 == 0) goto L52
            f2.e r5 = za.f.z0(r5)
            java.lang.Object r5 = r6.b(r5)
            java.util.Set r5 = (java.util.Set) r5
            return r5
        L52:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage.getStringSet(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object getStringSetOrPut(String str, Set<String> set, Continuation<? super Set<String>> continuation) {
        return getOrPut(f.z0(str), set, continuation);
    }

    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    public Object putBoolean(String str, boolean z5, Continuation<? super AbstractC3257g> continuation) {
        return writeIntoDataStore(f.w(str), Boolean.valueOf(z5), continuation);
    }

    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    public Object putFloat(String str, float f6, Continuation<? super AbstractC3257g> continuation) {
        return writeIntoDataStore(f.R(str), new Float(f6), continuation);
    }

    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    public Object putInt(String str, int i10, Continuation<? super AbstractC3257g> continuation) {
        return writeIntoDataStore(f.j0(str), new Integer(i10), continuation);
    }

    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    public Object putLong(String str, long j10, Continuation<? super AbstractC3257g> continuation) {
        return writeIntoDataStore(f.m0(str), new Long(j10), continuation);
    }

    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    public Object putString(String str, String str2, Continuation<? super AbstractC3257g> continuation) {
        return writeIntoDataStore(f.y0(str), str2, continuation);
    }

    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    public Object putStringSet(String str, Set<String> set, Continuation<? super AbstractC3257g> continuation) {
        return writeIntoDataStore(f.z0(str), set, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object remove(f2.C3255e r9, kotlin.coroutines.Continuation<? super f2.AbstractC3257g> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$remove$1
            if (r0 == 0) goto L13
            r0 = r10
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$remove$1 r0 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$remove$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$remove$1 r0 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$remove$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L44
            if (r2 != r3) goto L3c
            java.lang.Object r9 = r0.L$3
            f2.g r9 = (f2.AbstractC3257g) r9
            java.lang.Object r1 = r0.L$2
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r0.L$1
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage r2 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage) r2
            java.lang.Object r0 = r0.L$0
            f2.e r0 = (f2.C3255e) r0
            kotlin.ResultKt.a(r10)     // Catch: java.io.IOException -> L3a
            goto L78
        L3a:
            r10 = move-exception
            goto L7f
        L3c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L44:
            kotlin.ResultKt.a(r10)
            java.lang.String r10 = r9.f44413a
            java.lang.String r2 = "remove of "
            java.lang.String r10 = Rh.C.p(r2, r10)
            f2.b r2 = new f2.b
            r2.<init>(r3)
            android.content.Context r5 = r8.context     // Catch: java.io.IOException -> L7b
            b2.h r5 = r8.getPerseusDataStore(r5)     // Catch: java.io.IOException -> L7b
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$remove$2$1 r6 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$remove$2$1     // Catch: java.io.IOException -> L7b
            r7 = 0
            r6.<init>(r9, r7)     // Catch: java.io.IOException -> L7b
            r0.L$0 = r7     // Catch: java.io.IOException -> L7b
            r0.L$1 = r7     // Catch: java.io.IOException -> L7b
            r0.L$2 = r10     // Catch: java.io.IOException -> L7b
            r0.L$3 = r2     // Catch: java.io.IOException -> L7b
            r0.I$0 = r4     // Catch: java.io.IOException -> L7b
            r0.I$1 = r4     // Catch: java.io.IOException -> L7b
            r0.label = r3     // Catch: java.io.IOException -> L7b
            java.lang.Object r9 = A2.k.o(r5, r6, r0)     // Catch: java.io.IOException -> L7b
            if (r9 != r1) goto L75
            return r1
        L75:
            r1 = r10
            r10 = r9
            r9 = r2
        L78:
            f2.g r10 = (f2.AbstractC3257g) r10     // Catch: java.io.IOException -> L3a
            return r10
        L7b:
            r9 = move-exception
            r1 = r10
            r10 = r9
            r9 = r2
        L7f:
            com.deliveryhero.perseus.di.LoggerModule r0 = com.deliveryhero.perseus.di.LoggerModule.INSTANCE
            com.deliveryhero.perseus.logger.PerseusLogger r0 = r0.getPerseusLogger()
            java.lang.String r2 = "Perseus storage "
            java.lang.String r3 = " failed, value not persisted"
            java.lang.String r1 = A.B.m(r2, r1, r3)
            r0.w(r1, r10, r4)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage.remove(f2.e, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getBoolean(java.lang.String r5, boolean r6, kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getBoolean$2
            if (r0 == 0) goto L13
            r0 = r7
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getBoolean$2 r0 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getBoolean$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getBoolean$2 r0 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getBoolean$2
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            boolean r6 = r0.Z$0
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.a(r7)
            goto L48
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.a(r7)
            r7 = 0
            r0.L$0 = r7
            r0.Z$0 = r6
            r0.label = r3
            java.lang.Object r7 = r4.getBooleanOrNull(r5, r0)
            if (r7 != r1) goto L48
            return r1
        L48:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            if (r7 == 0) goto L51
            boolean r3 = r7.booleanValue()
            goto L55
        L51:
            if (r6 == 0) goto L54
            goto L55
        L54:
            r3 = 0
        L55:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage.getBoolean(java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getString(java.lang.String r5, java.lang.String r6, kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getString$2
            if (r0 == 0) goto L13
            r0 = r7
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getString$2 r0 = (com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getString$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getString$2 r0 = new com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$getString$2
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r5 = r0.L$1
            r6 = r5
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.a(r7)
            goto L4b
        L32:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3a:
            kotlin.ResultKt.a(r7)
            r7 = 0
            r0.L$0 = r7
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r7 = r4.getString(r5, r0)
            if (r7 != r1) goto L4b
            return r1
        L4b:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L50
            return r6
        L50:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage.getString(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public UnencryptedSharedPreferencesLocalStorage(android.content.Context r1, java.lang.String r2, dl.AbstractC3026C r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
        /*
            r0 = this;
            r5 = r4 & 2
            if (r5 == 0) goto Le
            java.lang.String r2 = r1.getPackageName()
            java.lang.String r5 = "_unencrypted_preferences"
            java.lang.String r2 = j0.f.h(r2, r5)
        Le:
            r4 = r4 & 4
            if (r4 == 0) goto L16
            kl.e r3 = dl.W.f42970a
            kl.d r3 = kl.ExecutorC4060d.f50774b
        L16:
            r0.<init>(r1, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage.<init>(android.content.Context, java.lang.String, dl.C, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
