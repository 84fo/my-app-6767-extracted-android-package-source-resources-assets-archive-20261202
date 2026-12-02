package backtraceio.library.common.serialization;

import p272lg.C7548f;
import p272lg.C7549g;
import p272lg.EnumC7545c;

/* JADX INFO: loaded from: classes.dex */
public class BacktraceGsonBuilder implements CustomGsonBuilder {
    @Override // backtraceio.library.common.serialization.CustomGsonBuilder
    public C7548f buildGson() {
        return new C7549g().m31330g(EnumC7545c.f28795f).m31327d(StackTraceElement.class, new StackTraceElementTypeAdapter()).m31328e(new ThrowableTypeAdapterFactory()).m31326b();
    }
}
