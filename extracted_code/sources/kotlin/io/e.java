package kotlin.io;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class e extends d {

    /* renamed from: b, reason: collision with root package name */
    public boolean f50867b;

    /* renamed from: c, reason: collision with root package name */
    public File[] f50868c;

    /* renamed from: d, reason: collision with root package name */
    public int f50869d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f50870e;

    @Override // kotlin.io.i
    public final File a() {
        boolean z5 = this.f50870e;
        File file = this.f50877a;
        if (!z5 && this.f50868c == null) {
            File[] listFiles = file.listFiles();
            this.f50868c = listFiles;
            if (listFiles == null) {
                this.f50870e = true;
            }
        }
        File[] fileArr = this.f50868c;
        if (fileArr != null) {
            int i10 = this.f50869d;
            Intrinsics.checkNotNull(fileArr);
            if (i10 < fileArr.length) {
                File[] fileArr2 = this.f50868c;
                Intrinsics.checkNotNull(fileArr2);
                int i11 = this.f50869d;
                this.f50869d = i11 + 1;
                return fileArr2[i11];
            }
        }
        if (this.f50867b) {
            return null;
        }
        this.f50867b = true;
        return file;
    }
}
