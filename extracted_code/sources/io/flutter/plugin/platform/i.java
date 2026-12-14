package io.flutter.plugin.platform;

import android.content.Context;

/* loaded from: classes.dex */
public abstract class i {
    private final Sh.n createArgsCodec;

    public i(Sh.n nVar) {
        this.createArgsCodec = nVar;
    }

    public abstract h create(Context context, int i10, Object obj);

    public final Sh.n getCreateArgsCodec() {
        return this.createArgsCodec;
    }
}
