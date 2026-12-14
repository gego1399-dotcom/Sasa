package com.oppwa.mobile.connect.core.nfc.model;

/* loaded from: classes4.dex */
public enum EmvTag {
    APPLICATION_IDENTIFIER(79, 5, 16),
    APPLICATION_FILE_LOCATOR(148, 0, 252),
    PRIMARY_ACCOUNT_NUMBER(90, 0, 10),
    APPLICATION_EXPIRATION_DATE(95, 36, 3, 3),
    PROCESSING_OPTIONS_DATA_OBJECT_LIST(159, 56, 0, Integer.MAX_VALUE),
    TERMINAL_TRANSACTION_QUALIFIERS(159, 102, 4, 4),
    UNPREDICTABLE_NUMBER(159, 55, 4, 4),
    TRACK_2_EQUIVALENT_DATA(87, 0, 19);


    /* renamed from: a, reason: collision with root package name */
    private final byte f39449a;

    /* renamed from: b, reason: collision with root package name */
    private final byte f39450b;

    /* renamed from: c, reason: collision with root package name */
    private final int f39451c;

    /* renamed from: d, reason: collision with root package name */
    private final int f39452d;

    EmvTag(int i10, int i11, int i12) {
        this((byte) i10, 0, i11, i12);
    }

    public byte getB1() {
        return this.f39449a;
    }

    public byte getB2() {
        return this.f39450b;
    }

    public int getMaxLength() {
        return this.f39452d;
    }

    public int getMinLength() {
        return this.f39451c;
    }

    EmvTag(int i10, int i11, int i12, int i13) {
        this.f39449a = (byte) i10;
        this.f39450b = (byte) i11;
        this.f39451c = i12;
        this.f39452d = i13;
    }

    public static EmvTag valueOf(byte b7) {
        return valueOf(b7, (byte) 0);
    }

    public static EmvTag valueOf(byte b7, byte b8) {
        for (EmvTag emvTag : values()) {
            if (emvTag.getB2() == 0) {
                if (emvTag.getB1() == b7) {
                    return emvTag;
                }
            } else {
                if (emvTag.getB1() == b7 && emvTag.getB2() == b8) {
                    return emvTag;
                }
            }
        }
        return null;
    }
}
