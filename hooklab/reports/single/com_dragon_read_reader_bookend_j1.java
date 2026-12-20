package com.dragon.read.reader.bookend;

import com.bytedance.covode.number.Covode;
import com.dragon.read.util.kotlin.UIKt;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpeV2;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: D:\download\Artk Projects\Android Artk tool\hooklab\reports\fanqie_dex\classes7.dex */
public final class j1 implements s08.b {
    static {
        Covode.recordClassIndex(653372);
    }

    public final void a(s08.d dVar) {
        CheckNpeV2.throwNpe1(dVar, 0);
        dVar.a();
        s08.b.a aVar = dVar.a;
        ReaderClient readerClient = aVar.a;
        if (readerClient.getReaderConfig().V()) {
            if (readerClient.getCatalogProvider().getIndex(aVar.b.getChapterId()) == readerClient.getCatalogProvider().Q() - 1) {
                com.dragon.reader.lib.parserlevel.model.page.d dVar2 = (IDragonPage) CollectionsKt.lastOrNull(aVar.c);
                if ((dVar2 instanceof com.dragon.reader.lib.parserlevel.model.page.d) && !com.dragon.read.reader.utils.z1.b(dVar2)) {
                    com.dragon.reader.lib.parserlevel.model.line.e eVarJ = dVar2.J();
                    if (eVarJ instanceof com.dragon.reader.lib.parserlevel.model.line.e) {
                        com.dragon.reader.lib.parserlevel.model.line.e eVar = eVarJ;
                        eVar.H2(eVar.getMarginBottom() + readerClient.getReaderConfig().getMarginBottom() + UIKt.getDp(20));
                    }
                }
            }
        }
    }
}
