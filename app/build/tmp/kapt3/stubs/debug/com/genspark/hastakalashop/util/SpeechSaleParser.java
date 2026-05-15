package com.genspark.hastakalashop.util;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\nB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a8\u0006\u000b"}, d2 = {"Lcom/genspark/hastakalashop/util/SpeechSaleParser;", "", "()V", "parse", "Lcom/genspark/hastakalashop/util/SpeechSaleParser$ParsedSale;", "transcript", "", "products", "", "Lcom/genspark/hastakalashop/data/ProductEntity;", "ParsedSale", "app_debug"})
public final class SpeechSaleParser {
    @org.jetbrains.annotations.NotNull()
    public static final com.genspark.hastakalashop.util.SpeechSaleParser INSTANCE = null;
    
    private SpeechSaleParser() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.genspark.hastakalashop.util.SpeechSaleParser.ParsedSale parse(@org.jetbrains.annotations.NotNull()
    java.lang.String transcript, @org.jetbrains.annotations.NotNull()
    java.util.List<com.genspark.hastakalashop.data.ProductEntity> products) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J\'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0007H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0018"}, d2 = {"Lcom/genspark/hastakalashop/util/SpeechSaleParser$ParsedSale;", "", "product", "Lcom/genspark/hastakalashop/data/ProductEntity;", "category", "", "quantity", "", "(Lcom/genspark/hastakalashop/data/ProductEntity;Ljava/lang/String;I)V", "getCategory", "()Ljava/lang/String;", "getProduct", "()Lcom/genspark/hastakalashop/data/ProductEntity;", "getQuantity", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
    public static final class ParsedSale {
        @org.jetbrains.annotations.NotNull()
        private final com.genspark.hastakalashop.data.ProductEntity product = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String category = null;
        private final int quantity = 0;
        
        public ParsedSale(@org.jetbrains.annotations.NotNull()
        com.genspark.hastakalashop.data.ProductEntity product, @org.jetbrains.annotations.NotNull()
        java.lang.String category, int quantity) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.genspark.hastakalashop.data.ProductEntity getProduct() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getCategory() {
            return null;
        }
        
        public final int getQuantity() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.genspark.hastakalashop.data.ProductEntity component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        public final int component3() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.genspark.hastakalashop.util.SpeechSaleParser.ParsedSale copy(@org.jetbrains.annotations.NotNull()
        com.genspark.hastakalashop.data.ProductEntity product, @org.jetbrains.annotations.NotNull()
        java.lang.String category, int quantity) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}