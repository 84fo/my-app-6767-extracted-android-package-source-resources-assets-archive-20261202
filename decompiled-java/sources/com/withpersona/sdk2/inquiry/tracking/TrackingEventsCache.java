package com.withpersona.sdk2.inquiry.tracking;

import com.withpersona.sdk2.inquiry.tracking.model.TrackingEvent;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6005b;
import gu.InterfaceC6009f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p257kv.C7389g;
import p257kv.InterfaceC7383a;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7229u;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001e\u001dB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsCache;", com.github.luben.zstd.BuildConfig.FLAVOR, "<init>", "()V", com.github.luben.zstd.BuildConfig.FLAVOR, "loggerId", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "event", com.github.luben.zstd.BuildConfig.FLAVOR, "add", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;Leu/b;)Ljava/lang/Object;", com.github.luben.zstd.BuildConfig.FLAVOR, "currentCount", "(Leu/b;)Ljava/lang/Object;", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventFlushSession;", "beginFlush", "(Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "flushToken", com.github.luben.zstd.BuildConfig.FLAVOR, "isSuccess", "onFlushFinished", "(Ljava/lang/String;ZLeu/b;)Ljava/lang/Object;", "Lkv/a;", "mutex", "Lkv/a;", com.github.luben.zstd.BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsCache$TrackingEventData;", "events", "Ljava/util/List;", "Companion", "TrackingEventData", "tracking-events_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class TrackingEventsCache {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static volatile TrackingEventsCache INSTANCE;
    public static final int NO_FLUSH_TOKEN = 0;

    @NotNull
    private final InterfaceC7383a mutex = C7389g.m30891b(false, 1, null);

    @NotNull
    private final List<TrackingEventData> events = new ArrayList();

    @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsCache$Companion;", com.github.luben.zstd.BuildConfig.FLAVOR, "<init>", "()V", "NO_FLUSH_TOKEN", com.github.luben.zstd.BuildConfig.FLAVOR, "INSTANCE", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsCache;", "setInstance", com.github.luben.zstd.BuildConfig.FLAVOR, "cache", "getInstance", "tracking-events_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final TrackingEventsCache getInstance() {
            return TrackingEventsCache.INSTANCE;
        }

        public final void setInstance(@NotNull TrackingEventsCache cache) {
            cache.getClass();
            TrackingEventsCache.INSTANCE = cache;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache$add$1 */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache", m26366f = "TrackingEventsCache.kt", m26367l = {94}, m26368m = "add")
    public static final class C33981 extends AbstractC6007d {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C33981(InterfaceC4681b<? super C33981> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TrackingEventsCache.this.add(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache$beginFlush$1 */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache", m26366f = "TrackingEventsCache.kt", m26367l = {94}, m26368m = "beginFlush")
    public static final class C33991 extends AbstractC6007d {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C33991(InterfaceC4681b<? super C33991> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TrackingEventsCache.this.beginFlush(null, this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache$currentCount$1 */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache", m26366f = "TrackingEventsCache.kt", m26367l = {94}, m26368m = "currentCount")
    public static final class C34001 extends AbstractC6007d {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C34001(InterfaceC4681b<? super C34001> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TrackingEventsCache.this.currentCount(this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache$onFlushFinished$1 */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache", m26366f = "TrackingEventsCache.kt", m26367l = {94}, m26368m = "onFlushFinished")
    public static final class C34011 extends AbstractC6007d {
        int I$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C34011(InterfaceC4681b<? super C34011> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TrackingEventsCache.this.onFlushFinished(null, false, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onFlushFinished$lambda$7$lambda$5(String str, TrackingEventData trackingEventData) {
        trackingEventData.getClass();
        return Intrinsics.m30301c(trackingEventData.getFlushToken(), str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object add(@NotNull String str, @NotNull TrackingEvent trackingEvent, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        C33981 c33981;
        String str2;
        InterfaceC7383a interfaceC7383a;
        if (interfaceC4681b instanceof C33981) {
            c33981 = (C33981) interfaceC4681b;
            int i10 = c33981.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c33981.label = i10 - Integer.MIN_VALUE;
            } else {
                c33981 = new C33981(interfaceC4681b);
            }
        } else {
            c33981 = new C33981(interfaceC4681b);
        }
        Object obj = c33981.result;
        Object objM24843e = C5447c.m24843e();
        int i11 = c33981.label;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            InterfaceC7383a interfaceC7383a2 = this.mutex;
            c33981.L$0 = str;
            c33981.L$1 = trackingEvent;
            c33981.L$2 = interfaceC7383a2;
            c33981.I$0 = 0;
            c33981.label = 1;
            if (interfaceC7383a2.mo221d(null, c33981) == objM24843e) {
                return objM24843e;
            }
            str2 = str;
            interfaceC7383a = interfaceC7383a2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7383a = (InterfaceC7383a) c33981.L$2;
            trackingEvent = (TrackingEvent) c33981.L$1;
            String str3 = (String) c33981.L$0;
            C13947o.m52701b(obj);
            str2 = str3;
        }
        try {
            this.events.add(new TrackingEventData(str2, trackingEvent, null, 4, null));
            return Unit.f28062a;
        } finally {
            interfaceC7383a.mo223f(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object beginFlush(@NotNull String str, @NotNull InterfaceC4681b<? super TrackingEventFlushSession> interfaceC4681b) {
        C33991 c33991;
        String str2;
        InterfaceC7383a interfaceC7383a;
        if (interfaceC4681b instanceof C33991) {
            c33991 = (C33991) interfaceC4681b;
            int i10 = c33991.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c33991.label = i10 - Integer.MIN_VALUE;
            } else {
                c33991 = new C33991(interfaceC4681b);
            }
        } else {
            c33991 = new C33991(interfaceC4681b);
        }
        Object obj = c33991.result;
        Object objM24843e = C5447c.m24843e();
        int i11 = c33991.label;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            InterfaceC7383a interfaceC7383a2 = this.mutex;
            c33991.L$0 = str;
            c33991.L$1 = interfaceC7383a2;
            c33991.I$0 = 0;
            c33991.label = 1;
            if (interfaceC7383a2.mo221d(null, c33991) == objM24843e) {
                return objM24843e;
            }
            str2 = str;
            interfaceC7383a = interfaceC7383a2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7383a = (InterfaceC7383a) c33991.L$1;
            str2 = (String) c33991.L$0;
            C13947o.m52701b(obj);
        }
        try {
            String string = UUID.randomUUID().toString();
            string.getClass();
            List listM30200c = C7218o.m30200c();
            for (TrackingEventData trackingEventData : this.events) {
                if (Intrinsics.m30301c(trackingEventData.getLoggerId(), str2) && !trackingEventData.isFlushing()) {
                    trackingEventData.setFlushToken(string);
                    listM30200c.add(trackingEventData.getEvent());
                }
            }
            return new TrackingEventFlushSession(C7218o.m30198a(listM30200c), string);
        } finally {
            interfaceC7383a.mo223f(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object currentCount(@NotNull InterfaceC4681b<? super Integer> interfaceC4681b) {
        C34001 c34001;
        InterfaceC7383a interfaceC7383a;
        if (interfaceC4681b instanceof C34001) {
            c34001 = (C34001) interfaceC4681b;
            int i10 = c34001.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c34001.label = i10 - Integer.MIN_VALUE;
            } else {
                c34001 = new C34001(interfaceC4681b);
            }
        } else {
            c34001 = new C34001(interfaceC4681b);
        }
        Object obj = c34001.result;
        Object objM24843e = C5447c.m24843e();
        int i11 = c34001.label;
        int i12 = 0;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            InterfaceC7383a interfaceC7383a2 = this.mutex;
            c34001.L$0 = interfaceC7383a2;
            c34001.I$0 = 0;
            c34001.label = 1;
            if (interfaceC7383a2.mo221d(null, c34001) == objM24843e) {
                return objM24843e;
            }
            interfaceC7383a = interfaceC7383a2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7383a = (InterfaceC7383a) c34001.L$0;
            C13947o.m52701b(obj);
        }
        try {
            List<TrackingEventData> list = this.events;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (!((TrackingEventData) it.next()).isFlushing() && (i12 = i12 + 1) < 0) {
                        C7220p.m30223s();
                    }
                }
            }
            return C6005b.m26363c(i12);
        } finally {
            interfaceC7383a.mo223f(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object onFlushFinished(@NotNull final String str, boolean z10, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        C34011 c34011;
        InterfaceC7383a interfaceC7383a;
        if (interfaceC4681b instanceof C34011) {
            c34011 = (C34011) interfaceC4681b;
            int i10 = c34011.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c34011.label = i10 - Integer.MIN_VALUE;
            } else {
                c34011 = new C34011(interfaceC4681b);
            }
        } else {
            c34011 = new C34011(interfaceC4681b);
        }
        Object obj = c34011.result;
        Object objM24843e = C5447c.m24843e();
        int i11 = c34011.label;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            interfaceC7383a = this.mutex;
            c34011.L$0 = str;
            c34011.L$1 = interfaceC7383a;
            c34011.Z$0 = z10;
            c34011.I$0 = 0;
            c34011.label = 1;
            if (interfaceC7383a.mo221d(null, c34011) == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = c34011.Z$0;
            InterfaceC7383a interfaceC7383a2 = (InterfaceC7383a) c34011.L$1;
            String str2 = (String) c34011.L$0;
            C13947o.m52701b(obj);
            interfaceC7383a = interfaceC7383a2;
            str = str2;
        }
        List<TrackingEventData> list = this.events;
        try {
            if (z10) {
                C6005b.m26361a(C7229u.m30248F(list, new Function1() { // from class: com.withpersona.sdk2.inquiry.tracking.b
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(TrackingEventsCache.onFlushFinished$lambda$7$lambda$5(str, (TrackingEventsCache.TrackingEventData) obj2));
                    }
                }));
            } else {
                for (TrackingEventData trackingEventData : list) {
                    if (Intrinsics.m30301c(trackingEventData.getFlushToken(), str)) {
                        trackingEventData.setFlushToken(null);
                    }
                }
                Unit unit = Unit.f28062a;
            }
            interfaceC7383a.mo223f(null);
            return Unit.f28062a;
        } catch (Throwable th2) {
            interfaceC7383a.mo223f(null);
            throw th2;
        }
    }

    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u001c"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsCache$TrackingEventData;", com.github.luben.zstd.BuildConfig.FLAVOR, "loggerId", com.github.luben.zstd.BuildConfig.FLAVOR, "event", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "flushToken", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;Ljava/lang/String;)V", "getLoggerId", "()Ljava/lang/String;", "getEvent", "()Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "getFlushToken", "setFlushToken", "(Ljava/lang/String;)V", "isFlushing", com.github.luben.zstd.BuildConfig.FLAVOR, "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", com.github.luben.zstd.BuildConfig.FLAVOR, "toString", "tracking-events_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class TrackingEventData {

        @NotNull
        private final TrackingEvent event;

        @Nullable
        private String flushToken;

        @NotNull
        private final String loggerId;

        public TrackingEventData(@NotNull String str, @NotNull TrackingEvent trackingEvent, @Nullable String str2) {
            str.getClass();
            trackingEvent.getClass();
            this.loggerId = str;
            this.event = trackingEvent;
            this.flushToken = str2;
        }

        public static /* synthetic */ TrackingEventData copy$default(TrackingEventData trackingEventData, String str, TrackingEvent trackingEvent, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = trackingEventData.loggerId;
            }
            if ((i10 & 2) != 0) {
                trackingEvent = trackingEventData.event;
            }
            if ((i10 & 4) != 0) {
                str2 = trackingEventData.flushToken;
            }
            return trackingEventData.copy(str, trackingEvent, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLoggerId() {
            return this.loggerId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TrackingEvent getEvent() {
            return this.event;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFlushToken() {
            return this.flushToken;
        }

        @NotNull
        public final TrackingEventData copy(@NotNull String loggerId, @NotNull TrackingEvent event, @Nullable String flushToken) {
            loggerId.getClass();
            event.getClass();
            return new TrackingEventData(loggerId, event, flushToken);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackingEventData)) {
                return false;
            }
            TrackingEventData trackingEventData = (TrackingEventData) other;
            return Intrinsics.m30301c(this.loggerId, trackingEventData.loggerId) && Intrinsics.m30301c(this.event, trackingEventData.event) && Intrinsics.m30301c(this.flushToken, trackingEventData.flushToken);
        }

        @NotNull
        public final TrackingEvent getEvent() {
            return this.event;
        }

        @Nullable
        public final String getFlushToken() {
            return this.flushToken;
        }

        @NotNull
        public final String getLoggerId() {
            return this.loggerId;
        }

        public int hashCode() {
            int iHashCode = (this.event.hashCode() + (this.loggerId.hashCode() * 31)) * 31;
            String str = this.flushToken;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final boolean isFlushing() {
            return this.flushToken != null;
        }

        public final void setFlushToken(@Nullable String str) {
            this.flushToken = str;
        }

        @NotNull
        public String toString() {
            return "TrackingEventData(loggerId=" + this.loggerId + ", event=" + this.event + ", flushToken=" + this.flushToken + ")";
        }

        public /* synthetic */ TrackingEventData(String str, TrackingEvent trackingEvent, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, trackingEvent, (i10 & 4) != 0 ? null : str2);
        }
    }
}
