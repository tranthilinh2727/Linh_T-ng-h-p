    package com.ra.session11ex12.vadilator;

    import com.ra.session11ex12.model.entity.User;
    import com.ra.session11ex12.repository.UserRepository;
    import org.springframework.beans.factory.annotation.Autowired;

    import javax.validation.ConstraintValidator;
    import javax.validation.ConstraintValidatorContext;

    public class UniqueUsernameValidator implements ConstraintValidator<UniqueUsername, String> {

        @Autowired
        private UserRepository userRepository;

        @Override
        public void initialize(UniqueUsername constraintAnnotation) {
            // có thể bỏ trống
        }

        @Override
        public boolean isValid(String username, ConstraintValidatorContext context) {
            if (username == null || username.trim().isEmpty()) {
                return true; // để @NotBlank xử lý
            }
            return userRepository.findUserByUsername(username) == null;
        }
    }

