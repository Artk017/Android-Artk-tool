package com.android.systemui.statusbar.notification;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
/* JADX INFO: loaded from: classes2.dex */
public interface SourceType {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final SourceType from(String str) {
            SourceType$Companion$from$1 sourceType$Companion$from$1 = new SourceType$Companion$from$1();
            sourceType$Companion$from$1.$name = str;
            VarHandle.storeStoreFence();
            return sourceType$Companion$from$1;
        }
    }

    static SourceType from(String str) {
        return Companion.from(str);
    }
}
