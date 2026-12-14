package com.braze.support;

import B5.a0;
import P4.y;
import android.util.Log;
import com.braze.support.BrazeLogger;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001>B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J?\u0010\u0010\u001a\u00020\u000f*\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r¢\u0006\u0004\b\u0010\u0010\u0011JC\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r¢\u0006\u0004\b\u0010\u0010\u0013J\u0011\u0010\u0014\u001a\u00020\u0004*\u00020\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u000f2\b\b\u0002\u0010\u0016\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b \u0010\u001fJ\u001b\u0010\u0005\u001a\u00020\u00042\n\u0010\"\u001a\u0006\u0012\u0002\b\u00030!H\u0007¢\u0006\u0004\b\u0005\u0010#J\u001b\u0010$\u001a\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rH\u0002¢\u0006\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010'RD\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u000f\u0018\u00010)8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b*\u0010+\u0012\u0004\b0\u0010\u0003\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/RD\u00102\u001a$\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u000f\u0018\u0001018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R0\u00108\u001a\u00020\u00192\u0006\u00108\u001a\u00020\u00198\u0006@FX\u0087\u000e¢\u0006\u0018\n\u0004\b8\u00109\u0012\u0004\b=\u0010\u0003\u001a\u0004\b:\u0010;\"\u0004\b<\u0010\u001c¨\u0006?"}, d2 = {"Lcom/braze/support/BrazeLogger;", "", "<init>", "()V", "", "getBrazeLogTag", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/braze/support/BrazeLogger$Priority;", RemoteMessageConst.Notification.PRIORITY, "", "tr", "", "skipSdkDebug", "Lkotlin/Function0;", "message", "", "brazelog", "(Ljava/lang/Object;Lcom/braze/support/BrazeLogger$Priority;Ljava/lang/Throwable;ZLkotlin/jvm/functions/Function0;)V", "tag", "(Ljava/lang/String;Lcom/braze/support/BrazeLogger$Priority;Ljava/lang/Throwable;ZLkotlin/jvm/functions/Function0;)V", "brazeLogTag", "(Ljava/lang/Object;)Ljava/lang/String;", "returnOnDebug", "checkForSystemLogLevelProperty", "(Z)V", "", "initialLogLevel", "setInitialLogLevelFromConfiguration", "(I)V", RemoteMessageConst.MessageBody.MSG, "w", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "e", "Ljava/lang/Class;", "classForTag", "(Ljava/lang/Class;)Ljava/lang/String;", "toStringSafe", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/String;", "isSystemPropLogLevelSet", "Z", "hasLogLevelBeenSetForAppRun", "Lkotlin/Function3;", "onLoggedCallback", "LKj/n;", "getOnLoggedCallback", "()LKj/n;", "setOnLoggedCallback", "(LKj/n;)V", "getOnLoggedCallback$annotations", "Lkotlin/Function4;", "sdkDebuggerCallback", "LKj/o;", "getSdkDebuggerCallback$android_sdk_base_release", "()LKj/o;", "setSdkDebuggerCallback$android_sdk_base_release", "(LKj/o;)V", "logLevel", "I", "getLogLevel", "()I", "setLogLevel", "getLogLevel$annotations", "Priority", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BrazeLogger {
    private static boolean hasLogLevelBeenSetForAppRun;
    private static boolean isSystemPropLogLevelSet;
    private static Kj.n onLoggedCallback;
    private static Kj.o sdkDebuggerCallback;
    public static final BrazeLogger INSTANCE = new BrazeLogger();
    private static int logLevel = 4;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/braze/support/BrazeLogger$Priority;", "", "logLevel", "", "<init>", "(Ljava/lang/String;II)V", "getLogLevel", "()I", "D", "I", "E", "V", "W", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Priority {
        private static final /* synthetic */ Dj.a $ENTRIES;
        private static final /* synthetic */ Priority[] $VALUES;
        private final int logLevel;

        /* renamed from: D, reason: collision with root package name */
        public static final Priority f25325D = new Priority("D", 0, 3);

        /* renamed from: I, reason: collision with root package name */
        public static final Priority f25327I = new Priority("I", 1, 4);

        /* renamed from: E, reason: collision with root package name */
        public static final Priority f25326E = new Priority("E", 2, 6);

        /* renamed from: V, reason: collision with root package name */
        public static final Priority f25328V = new Priority("V", 3, 2);

        /* renamed from: W, reason: collision with root package name */
        public static final Priority f25329W = new Priority("W", 4, 5);

        private static final /* synthetic */ Priority[] $values() {
            return new Priority[]{f25325D, f25327I, f25326E, f25328V, f25329W};
        }

        static {
            Priority[] $values = $values();
            $VALUES = $values;
            $ENTRIES = y.P($values);
        }

        private Priority(String str, int i10, int i11) {
            this.logLevel = i11;
        }

        public static Priority valueOf(String str) {
            return (Priority) Enum.valueOf(Priority.class, str);
        }

        public static Priority[] values() {
            return (Priority[]) $VALUES.clone();
        }

        public final int getLogLevel() {
            return this.logLevel;
        }
    }

    private BrazeLogger() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _set_logLevel_$lambda$0(int i10) {
        return j0.f.f(i10, "Log level already set via system property. BrazeLogger.setLogLevel() ignored for level: ");
    }

    public static /* synthetic */ void brazelog$default(BrazeLogger brazeLogger, Object obj, Priority priority, Throwable th2, boolean z5, Function0 function0, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            priority = Priority.f25325D;
        }
        Priority priority2 = priority;
        if ((i10 & 2) != 0) {
            th2 = null;
        }
        Throwable th3 = th2;
        if ((i10 & 4) != 0) {
            z5 = false;
        }
        brazeLogger.brazelog(obj, priority2, th3, z5, (Function0<String>) function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String brazelog$lambda$7(Function0 function0) {
        return INSTANCE.toStringSafe(function0);
    }

    public static final void checkForSystemLogLevelProperty(boolean returnOnDebug) {
        String a2 = w.a("log.tag.BRAZE");
        if ("verbose".equalsIgnoreCase(StringsKt.g2(w.a("log.tag.APPBOY")).toString()) || "verbose".equalsIgnoreCase(StringsKt.g2(a2).toString())) {
            setLogLevel(2);
            isSystemPropLogLevelSet = true;
            BrazeLogger brazeLogger = INSTANCE;
            brazelog$default(brazeLogger, (Object) brazeLogger, Priority.f25327I, (Throwable) null, false, (Function0) new b6.l(22), 6, (Object) null);
        }
    }

    public static /* synthetic */ void checkForSystemLogLevelProperty$default(boolean z5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z5 = true;
        }
        checkForSystemLogLevelProperty(z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String checkForSystemLogLevelProperty$lambda$1() {
        return "BrazeLogger log level set to VERBOSE via device system property for BRAZE/APPBOY. Note that subsequent calls to BrazeLogger.setLogLevel() will have no effect.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String e$lambda$6(String str) {
        return str;
    }

    public static final String getBrazeLogTag(Class<?> classForTag) {
        Intrinsics.d(classForTag, "classForTag");
        String name = classForTag.getName();
        int length = name.length();
        if (length <= 65) {
            Intrinsics.checkNotNull(name);
        } else {
            Intrinsics.checkNotNull(name);
            name = name.substring(length - 65);
            Intrinsics.c(name, "substring(...)");
        }
        return "Braze v40.1.1 .".concat(name);
    }

    public static final void setInitialLogLevelFromConfiguration(int initialLogLevel) {
        if (hasLogLevelBeenSetForAppRun) {
            return;
        }
        setLogLevel(initialLogLevel);
    }

    public static final void setLogLevel(final int i10) {
        if (isSystemPropLogLevelSet) {
            BrazeLogger brazeLogger = INSTANCE;
            brazelog$default(brazeLogger, (Object) brazeLogger, Priority.f25329W, (Throwable) null, false, new Function0() { // from class: c6.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    String _set_logLevel_$lambda$0;
                    _set_logLevel_$lambda$0 = BrazeLogger._set_logLevel_$lambda$0(i10);
                    return _set_logLevel_$lambda$0;
                }
            }, 6, (Object) null);
        } else {
            hasLogLevelBeenSetForAppRun = true;
            logLevel = i10;
        }
    }

    private final String toStringSafe(Function0<? extends Object> function0) {
        try {
            return String.valueOf(function0.invoke());
        } catch (Exception unused) {
            return "";
        }
    }

    public static final void w(String tag, String msg) {
        Intrinsics.d(tag, "tag");
        Intrinsics.d(msg, "msg");
        w$default(tag, msg, null, 4, null);
    }

    public static /* synthetic */ void w$default(String str, String str2, Throwable th2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            th2 = null;
        }
        w(str, str2, th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String w$lambda$5(String str) {
        return str;
    }

    public final String brazeLogTag(Object obj) {
        Intrinsics.d(obj, "<this>");
        String name = obj.getClass().getName();
        Intrinsics.checkNotNull(name);
        String Z12 = StringsKt.Z1(name, '$');
        String Y1 = StringsKt.Y1('.', Z12, Z12);
        return Y1.length() == 0 ? getBrazeLogTag(name) : getBrazeLogTag(Y1);
    }

    public final void brazelog(Object obj, Priority priority, Throwable th2, boolean z5, Function0<String> message) {
        Intrinsics.d(obj, "<this>");
        Intrinsics.d(priority, "priority");
        Intrinsics.d(message, "message");
        if (logLevel <= priority.getLogLevel() || sdkDebuggerCallback != null) {
            brazelog(brazeLogTag(obj), priority, th2, z5, message);
        }
    }

    public final void setSdkDebuggerCallback$android_sdk_base_release(Kj.o oVar) {
        sdkDebuggerCallback = oVar;
    }

    public static final void e(String tag, String msg, Throwable tr) {
        Intrinsics.d(tag, "tag");
        Intrinsics.d(msg, "msg");
        Intrinsics.d(tr, "tr");
        brazelog$default(INSTANCE, tag, Priority.f25325D, tr, false, (Function0) new b6.m(msg, 19), 8, (Object) null);
    }

    public static final void w(String tag, String msg, Throwable tr) {
        Intrinsics.d(tag, "tag");
        Intrinsics.d(msg, "msg");
        brazelog$default(INSTANCE, tag, Priority.f25329W, tr, false, (Function0) new b6.m(msg, 18), 8, (Object) null);
    }

    public static /* synthetic */ void brazelog$default(BrazeLogger brazeLogger, String str, Priority priority, Throwable th2, boolean z5, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            priority = Priority.f25325D;
        }
        Priority priority2 = priority;
        if ((i10 & 4) != 0) {
            th2 = null;
        }
        Throwable th3 = th2;
        if ((i10 & 8) != 0) {
            z5 = false;
        }
        brazeLogger.brazelog(str, priority2, th3, z5, (Function0<String>) function0);
    }

    public final void brazelog(String tag, Priority priority, Throwable tr, boolean skipSdkDebug, Function0<String> message) {
        Kj.o oVar;
        Intrinsics.d(tag, "tag");
        Intrinsics.d(priority, "priority");
        Intrinsics.d(message, "message");
        Lazy lazy = LazyKt.lazy(new a0(2, message));
        Kj.n nVar = onLoggedCallback;
        if (nVar != null) {
            nVar.invoke(priority, lazy.getValue(), tr);
        }
        if (!skipSdkDebug && (oVar = sdkDebuggerCallback) != null) {
            oVar.invoke(tag, priority, lazy.getValue(), tr);
        }
        if (logLevel <= priority.getLogLevel()) {
            int i10 = b.f25332a[priority.ordinal()];
            if (i10 == 1) {
                if (tr == null) {
                    return;
                } else {
                    return;
                }
            }
            if (i10 == 2) {
                if (tr == null) {
                    return;
                } else {
                    return;
                }
            }
            if (i10 == 3) {
                if (tr == null) {
                    Log.w(tag, (String) lazy.getValue());
                    return;
                } else {
                    Log.e(tag, (String) lazy.getValue(), tr);
                    return;
                }
            }
            if (i10 == 4) {
                if (tr == null) {
                    Log.w(tag, (String) lazy.getValue());
                    return;
                } else {
                    Log.w(tag, (String) lazy.getValue(), tr);
                    return;
                }
            }
            if (i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            if (tr == null) {
            }
        }
    }

    public final String getBrazeLogTag(String str) {
        Intrinsics.d(str, "<this>");
        return "Braze v40.1.1 .".concat(str);
    }
}
