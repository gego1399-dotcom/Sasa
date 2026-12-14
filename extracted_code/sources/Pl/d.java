package Pl;

import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.LogRecord;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final class d extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public static final d f12512a = new d();

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }

    @Override // java.util.logging.Handler
    public final void publish(LogRecord record) {
        int min;
        Intrinsics.d(record, "record");
        CopyOnWriteArraySet copyOnWriteArraySet = c.f12510a;
        String loggerName = record.getLoggerName();
        Intrinsics.c(loggerName, "record.loggerName");
        int g8 = jc.g.g(record);
        String message = record.getMessage();
        Intrinsics.c(message, "record.message");
        Throwable thrown = record.getThrown();
        String str = (String) c.f12511b.get(loggerName);
        if (str == null) {
            str = StringsKt.d2(23, loggerName);
        }
        if (Log.isLoggable(str, g8)) {
            if (thrown != null) {
                message = message + '\n' + Log.getStackTraceString(thrown);
            }
            int length = message.length();
            int i10 = 0;
            while (i10 < length) {
                int D12 = StringsKt.D1(message, '\n', i10, 4);
                if (D12 == -1) {
                    D12 = length;
                }
                while (true) {
                    min = Math.min(D12, i10 + 4000);
                    String substring = message.substring(i10, min);
                    Intrinsics.c(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    Log.println(g8, str, substring);
                    if (min >= D12) {
                        break;
                    } else {
                        i10 = min;
                    }
                }
                i10 = min + 1;
            }
        }
    }
}
