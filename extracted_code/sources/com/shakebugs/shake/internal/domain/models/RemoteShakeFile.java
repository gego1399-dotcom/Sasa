package com.shakebugs.shake.internal.domain.models;

import Ne.a;
import java.io.Serializable;

/* loaded from: classes4.dex */
public final class RemoteShakeFile implements Serializable {

    @a
    private final String url;

    public RemoteShakeFile(String str) {
        this.url = str;
    }

    public String getUrl() {
        return this.url;
    }
}
