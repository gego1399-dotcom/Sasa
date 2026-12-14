package com.oppwa.mobile.connect.provider.parser;

@FunctionalInterface
/* loaded from: classes4.dex */
public interface ResponseParser<T> {
    T parse(String str);
}
