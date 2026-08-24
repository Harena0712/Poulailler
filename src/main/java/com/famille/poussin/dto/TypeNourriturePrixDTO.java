package com.famille.poussin.dto;

import com.famille.poussin.model.PrixNourriture;
import com.famille.poussin.model.TypeNourriture;

public class TypeNourriturePrixDTO {
    private TypeNourriture typeNourriture;
    private PrixNourriture prixNourriture;

    
    public TypeNourriturePrixDTO() {}

    public TypeNourriturePrixDTO(TypeNourriture typeNourriture, PrixNourriture prixNourriture) {
        this.typeNourriture = typeNourriture;
        this.prixNourriture = prixNourriture;
   }


    public TypeNourriture getTypeNourriture() {
        return typeNourriture;
    }
    public void setTypeNourriture(TypeNourriture typeNourriture) {
        this.typeNourriture = typeNourriture;
    }

    public PrixNourriture getPrixNourriture() {
        return prixNourriture;
    }
    public void setPrixNourriture(PrixNourriture prixNourriture) {
        this.prixNourriture = prixNourriture;
    }

}
