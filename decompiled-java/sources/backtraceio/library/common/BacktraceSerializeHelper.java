package backtraceio.library.common;

import backtraceio.library.common.serialization.BacktraceGsonBuilder;
import p272lg.C7548f;

/* JADX INFO: loaded from: classes.dex */
public class BacktraceSerializeHelper {
    public static <T> T fromJson(String str, Class<T> cls) {
        return (T) fromJson(new BacktraceGsonBuilder().buildGson(), str, cls);
    }

    public static String toJson(Object obj) {
        return toJson(new BacktraceGsonBuilder().buildGson(), obj);
    }

    public static <T> T fromJson(C7548f c7548f, String str, Class<T> cls) {
        return (T) c7548f.m31293h(str, cls);
    }

    public static String toJson(C7548f c7548f, Object obj) {
        return c7548f.m31302r(obj);
    }
}
