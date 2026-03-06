package com.tashmatov.petproject.tgbot.springbot.bot.service;

import com.tashmatov.petproject.tgbot.springbot.bot.model.Promocode;
import com.tashmatov.petproject.tgbot.springbot.bot.model.repo.PromocodeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class PromoService {


    private final PromocodeRepository promocodeRepository;

    public PromoService(PromocodeRepository promocodeRepository) {
        this.promocodeRepository = promocodeRepository;
    }

    @Transactional
    public String getAndActivatePromocode() {
        Optional<Promocode> promo = promocodeRepository.findRandomUnusedPromo();

        if (promo.isPresent()) {
            Promocode promocode = promo.get();
            promocode.setActivated(true);
            promocodeRepository.save(promocode);

            return promocode.getCode();
        }
        return null;
    }
}
