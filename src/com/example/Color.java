package com.example;

// enum containing all the colors
// each color/constant has three attributes: Type and the two mixing color
public enum Color {
    
        // Primary colors
        RED(cType.PRIMARY, null, null),
        BLUE(cType.PRIMARY, null, null),
        YELLOW(cType.PRIMARY, null, null),
        
        // Secondary colors
        GREEN(cType.SECONDARY, BLUE, YELLOW),
        ORANGE(cType.SECONDARY, RED, YELLOW),
        PURPLE(cType.SECONDARY, RED, BLUE),
        
        // Tertiary colors
        VERMILION(cType.TERTIARY, RED, ORANGE),
        AMBER(cType.TERTIARY, RED, YELLOW),
        CHARTREUSE(cType.TERTIARY, YELLOW, GREEN),
        TEAL(cType.TERTIARY, BLUE, GREEN),
        VIOLET(cType.TERTIARY, BLUE, PURPLE),
        MAGENTA(cType.TERTIARY, RED, PURPLE);
        
        // Color types
        enum cType {
            PRIMARY,
            SECONDARY,
            TERTIARY
        }
        
        private final cType type;
        private final Color mix1;
        private final Color mix2;
        
        Color(cType type, Color mix1, Color mix2) {
            this.type = type;
            this.mix1 = mix1;
            this.mix2 = mix2;
        }
        
        // If color is a Primary color (Type but NO color mix)
        public cType getCType() {
            return type;
        }
        
        // If color is Secondary or Tertiary (Type plus color mix)
        public String getMix() {
            if (type == cType.PRIMARY) {
                return "Colors cannot be mixed together to produce a primary color.";
            }
            return "Mix together " + mix1 + " and " + mix2 + " paint.";
        }
        
        @Override
        public String toString() {
            return name().toLowerCase();
        }
        
    }
