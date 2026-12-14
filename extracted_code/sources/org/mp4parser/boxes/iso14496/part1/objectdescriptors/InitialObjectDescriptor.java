package org.mp4parser.boxes.iso14496.part1.objectdescriptors;

import h1.AbstractC3533l;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import zm.a;

/* loaded from: classes4.dex */
public abstract class InitialObjectDescriptor extends ObjectDescriptorBase {
    int audioProfileLevelIndication;
    int graphicsProfileLevelIndication;
    int includeInlineProfileLevelFlag;
    int oDProfileLevelIndication;
    private int objectDescriptorId;
    int sceneProfileLevelIndication;
    int urlFlag;
    int urlLength;
    String urlString;
    int visualProfileLevelIndication;
    List<ESDescriptor> esDescriptors = new ArrayList();
    List<ExtensionDescriptor> extensionDescriptors = new ArrayList();
    List<BaseDescriptor> unknownDescriptors = new ArrayList();

    @Override // org.mp4parser.boxes.iso14496.part1.objectdescriptors.BaseDescriptor
    public void parseDetail(ByteBuffer byteBuffer) throws IOException {
        int i10;
        int u = a.u(byteBuffer);
        this.objectDescriptorId = (65472 & u) >> 6;
        this.urlFlag = (u & 63) >> 5;
        this.includeInlineProfileLevelFlag = (u & 31) >> 4;
        int size = getSize();
        int i11 = size - 2;
        if (this.urlFlag == 1) {
            int a2 = a.a(byteBuffer.get());
            this.urlLength = a2;
            this.urlString = a.s(a2, byteBuffer);
            i10 = i11 - (this.urlLength + 1);
        } else {
            this.oDProfileLevelIndication = a.a(byteBuffer.get());
            this.sceneProfileLevelIndication = a.a(byteBuffer.get());
            this.audioProfileLevelIndication = a.a(byteBuffer.get());
            this.visualProfileLevelIndication = a.a(byteBuffer.get());
            this.graphicsProfileLevelIndication = a.a(byteBuffer.get());
            i10 = size - 7;
            if (i10 > 2) {
                BaseDescriptor createFrom = ObjectDescriptorFactory.createFrom(-1, byteBuffer);
                i10 -= createFrom.getSize();
                if (createFrom instanceof ESDescriptor) {
                    this.esDescriptors.add((ESDescriptor) createFrom);
                } else {
                    this.unknownDescriptors.add(createFrom);
                }
            }
        }
        if (i10 > 2) {
            BaseDescriptor createFrom2 = ObjectDescriptorFactory.createFrom(-1, byteBuffer);
            if (createFrom2 instanceof ExtensionDescriptor) {
                this.extensionDescriptors.add((ExtensionDescriptor) createFrom2);
            } else {
                this.unknownDescriptors.add(createFrom2);
            }
        }
    }

    @Override // org.mp4parser.boxes.iso14496.part1.objectdescriptors.BaseDescriptor
    public String toString() {
        StringBuilder sb2 = new StringBuilder("InitialObjectDescriptor{objectDescriptorId=");
        sb2.append(this.objectDescriptorId);
        sb2.append(", urlFlag=");
        sb2.append(this.urlFlag);
        sb2.append(", includeInlineProfileLevelFlag=");
        sb2.append(this.includeInlineProfileLevelFlag);
        sb2.append(", urlLength=");
        sb2.append(this.urlLength);
        sb2.append(", urlString='");
        sb2.append(this.urlString);
        sb2.append("', oDProfileLevelIndication=");
        sb2.append(this.oDProfileLevelIndication);
        sb2.append(", sceneProfileLevelIndication=");
        sb2.append(this.sceneProfileLevelIndication);
        sb2.append(", audioProfileLevelIndication=");
        sb2.append(this.audioProfileLevelIndication);
        sb2.append(", visualProfileLevelIndication=");
        sb2.append(this.visualProfileLevelIndication);
        sb2.append(", graphicsProfileLevelIndication=");
        sb2.append(this.graphicsProfileLevelIndication);
        sb2.append(", esDescriptors=");
        sb2.append(this.esDescriptors);
        sb2.append(", extensionDescriptors=");
        sb2.append(this.extensionDescriptors);
        sb2.append(", unknownDescriptors=");
        return AbstractC3533l.k(sb2, this.unknownDescriptors, '}');
    }
}
