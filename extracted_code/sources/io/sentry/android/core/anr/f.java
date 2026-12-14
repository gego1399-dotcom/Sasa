package io.sentry.android.core.anr;

import io.sentry.util.p;
import java.io.DataOutputStream;
import java.nio.charset.Charset;

/* loaded from: classes4.dex */
public final class f implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final StackTraceElement[] f48322a;

    /* renamed from: b, reason: collision with root package name */
    public final long f48323b;

    public f(long j10, StackTraceElement[] stackTraceElementArr) {
        this.f48323b = j10;
        this.f48322a = stackTraceElementArr;
    }

    public final void a(DataOutputStream dataOutputStream) {
        dataOutputStream.writeShort(1);
        dataOutputStream.writeLong(this.f48323b);
        StackTraceElement[] stackTraceElementArr = this.f48322a;
        dataOutputStream.writeInt(stackTraceElementArr.length);
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            String className = stackTraceElement.getClassName();
            Charset charset = p.f49623a;
            String str = "";
            if (className == null) {
                className = "";
            }
            dataOutputStream.writeUTF(className);
            String methodName = stackTraceElement.getMethodName();
            if (methodName == null) {
                methodName = "";
            }
            dataOutputStream.writeUTF(methodName);
            String fileName = stackTraceElement.getFileName();
            dataOutputStream.writeBoolean(fileName == null);
            if (fileName != null) {
                str = fileName;
            }
            dataOutputStream.writeUTF(str);
            dataOutputStream.writeInt(stackTraceElement.getLineNumber());
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f48323b, ((f) obj).f48323b);
    }
}
