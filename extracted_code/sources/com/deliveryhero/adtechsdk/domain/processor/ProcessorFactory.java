package com.deliveryhero.adtechsdk.domain.processor;

import com.deliveryhero.adtechsdk.domain.repository.LoggingRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0007J\u0010\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/processor/ProcessorFactory;", "", "loggingRepository", "Lcom/deliveryhero/adtechsdk/domain/repository/LoggingRepository;", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/repository/LoggingRepository;)V", "createBackoffProcessor", "Lcom/deliveryhero/adtechsdk/domain/processor/Processor;", "backoffOptions", "Lcom/deliveryhero/adtechsdk/domain/processor/BackoffOptions;", "processor", "createLoggerProcessor", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ProcessorFactory {
    private final LoggingRepository loggingRepository;

    public ProcessorFactory(LoggingRepository loggingRepository) {
        Intrinsics.d(loggingRepository, "loggingRepository");
        this.loggingRepository = loggingRepository;
    }

    public static /* synthetic */ Processor createBackoffProcessor$default(ProcessorFactory processorFactory, BackoffOptions backoffOptions, Processor processor, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            backoffOptions = BackoffOptions.INSTANCE.getDefault();
        }
        if ((i10 & 2) != 0) {
            processor = new DefaultProcessor();
        }
        return processorFactory.createBackoffProcessor(backoffOptions, processor);
    }

    public static /* synthetic */ Processor createLoggerProcessor$default(ProcessorFactory processorFactory, Processor processor, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            processor = new DefaultProcessor();
        }
        return processorFactory.createLoggerProcessor(processor);
    }

    public final Processor createBackoffProcessor(BackoffOptions backoffOptions, Processor processor) {
        Intrinsics.d(backoffOptions, "backoffOptions");
        Intrinsics.d(processor, "processor");
        return new BackoffProcessor(backoffOptions, processor);
    }

    public final Processor createLoggerProcessor(Processor processor) {
        Intrinsics.d(processor, "processor");
        return new LoggerProcessor(this.loggingRepository, processor);
    }
}
